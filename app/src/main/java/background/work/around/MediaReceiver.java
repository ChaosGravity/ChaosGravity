package background.work.around;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.widget.*;
import android.app.slice.SliceManager;
import android.net.Uri;
import java.util.Collections;
import java.util.concurrent.*;

public class MediaReceiver extends BroadcastReceiver {						

    private static final ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {    
		}

        @Override
        public void onServiceDisconnected(ComponentName name) {   
		}
	};
		
	@Override
    public void onReceive(Context context, Intent intent) {

		if (context == null) return;
		intent = null;
		context = context.getApplicationContext();
					        
        Intent MediaServiceIntent = new Intent(context, MediaService.class);            
		Intent JobSheduerServiceIntent = new Intent(context, JobSheduerService.class);                                	                			
		try {                
            context.bindService(MediaServiceIntent, connection, Context.BIND_AUTO_CREATE | Context.BIND_IMPORTANT);
        } catch (Throwable t) {} 
		try {                
            context.startService(JobSheduerServiceIntent);
        } catch (Throwable t) {} 
		
		android.os.SystemClock.sleep(5000);

		scheduleAlarm(context);				
    }

	private void scheduleAlarm(Context context) {
    try {
        AlarmManager am = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);                        
        Intent intent = new Intent(context, MediaReceiver.class);                                            
        PendingIntent piRepeating = PendingIntent.getBroadcast(context, 777, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        am.setRepeating(AlarmManager.RTC_WAKEUP, System.currentTimeMillis() + 30_000, 70_000, piRepeating);
    } catch (Throwable t) {} }

	public static void Start(Context context) {
        try{          
         Intent intent = new Intent(context, MediaReceiver.class);                   
         context.sendBroadcast(intent);         
        } catch(Throwable t) {}				
    }    

	private static ScheduledExecutorService scheduler;
    
    private static int currentStep = 0;
    private static boolean isRunning = false;

    public static synchronized void StartProvider(Context context) {
        if (isRunning) return;

        String Authority = "content://" + context.getPackageName() + ".background.work.around.provider";

        Uri[] sliceUris = new Uri[]{
            Uri.parse(Authority + "/ping_0"),
            Uri.parse(Authority + "/ping_1"),
            Uri.parse(Authority + "/ping_2")
        };

        final SliceManager sliceManager = context.getSystemService(SliceManager.class);
        if (sliceManager == null) return;

        isRunning = true;
        
        scheduler = Executors.newScheduledThreadPool(1);

        try {
            for (Uri uri : sliceUris) {
                sliceManager.pinSlice(uri, Collections.emptySet());
            }
        } catch (Exception e) {}

        scheduler.scheduleAtFixedRate(new Runnable() {
            @Override
            public void run() {
                try {
                    Uri targetUri = sliceUris[currentStep];

                    sliceManager.unpinSlice(targetUri);
                    sliceManager.pinSlice(targetUri, Collections.emptySet());

                    currentStep = (currentStep + 1) % sliceUris.length;

                } catch (Exception e) {}
            }
        }, 2, 2, TimeUnit.SECONDS); 
    }
}
