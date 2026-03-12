/*******************************************************************
 * Created by the JDE: Thu Mar 12 11:17:27 EDT 2026
 * WARNING: If you are editing this file from outside the JDE, you
 * should make sure to load the changes back into the JDE by setting
 * the preference "Check for outside changes..." in the "Text Editor"
 * preference tab or reload the component manually.
 * Otherwise you will lose your changes next time the file is generated.
 *******************************************************************/

package WaitLibrary;

import aos.jack.jak.util.timer.DilatedClock;
import aos.jack.util.thread.Semaphore;

/**
 * 
 */public agent Agent_1 extends Agent {
    #has capability WaitCapability wc;
    #private data Semaphore mutex();

    public Agent_1()
    {
        super("WaitLibrary");
        Init();
    }

    public void Init()
    {
        this.timer = new DilatedClock(1d, this.timer);
        this.timer.setTime(0L);  
    }

    public void SetDilation(double dDilation)
    { 
        ((DilatedClock)this.timer).setDilation(dDilation);
    }

}
