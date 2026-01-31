/*    */ package start;
/*    */ 
/*    */ import javax.microedition.lcdui.Display;
/*    */ import javax.microedition.midlet.MIDlet;
/*    */ import javax.microedition.midlet.MIDletStateChangeException;
/*    */ 
/*    */ public class MainMID
/*    */   extends MIDlet
/*    */ {
/*    */   public static Display display;
/*    */   
/*    */   public MainMID() {
/* 13 */     display = Display.getDisplay(this);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void destroyApp(boolean arg0) throws MIDletStateChangeException {}
/*    */ 
/*    */ 
/*    */   
/*    */   protected void pauseApp() {}
/*    */ 
/*    */ 
/*    */   
/*    */   protected void startApp() throws MIDletStateChangeException {}
/*    */ 
/*    */   
/*    */   public void exit() {
/*    */     try {
/* 31 */       destroyApp(true);
/* 32 */     } catch (MIDletStateChangeException e) {
/* 33 */       e.printStackTrace();
/*    */     } 
/* 35 */     notifyDestroyed();
/*    */   }
/*    */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\start\MainMID.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */