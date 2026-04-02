# WaitClassLibrary for JDE

## Setup

1. Add `WaitLibrary.jar` to the JDE Project Classpath.

2. Add the import statement:

   ```java
   import WaitLibrary.*;
   ```

3. Add the `WaitCapability` to an Agent or Capability:

   ```
   #has capability WaitCapability wc;
   ```

4. Add the Wait method to the Agent:

   ```java
   public void Wait(double dValue1)
   {
       postEvent(wc.we.post(dValue1));
       mutex.threadWait();
   }
   ```
