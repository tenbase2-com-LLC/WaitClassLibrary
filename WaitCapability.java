/*******************************************************************
 * Created by the JDE: Thu Mar 12 11:17:27 EDT 2026
 * WARNING: If you are editing this file from outside the JDE, you
 * should make sure to load the changes back into the JDE by setting
 * the preference "Check for outside changes..." in the "Text Editor"
 * preference tab or reload the component manually.
 * Otherwise you will lose your changes next time the file is generated.
 *******************************************************************/

package WaitLibrary;

import aos.jack.util.thread.Semaphore;

/**
 * 
 */public capability WaitCapability extends Capability {
    #handles event WaitEvent;
    #posts event WaitEvent we;
    #uses plan WaitPlan;
    #imports data Semaphore mutex();

}
