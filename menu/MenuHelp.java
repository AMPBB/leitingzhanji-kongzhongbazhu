/*    */ package menu;
/*    */ 
/*    */ import javax.microedition.lcdui.Canvas;
/*    */ import javax.microedition.lcdui.Displayable;
/*    */ import javax.microedition.lcdui.Graphics;
/*    */ import resource.ResInit;
/*    */ import start.MainMID;
/*    */ 
/*    */ public class MenuHelp extends Canvas implements Runnable {
/* 10 */   private MainMenu mainMenu = null;
/* 11 */   private Thread thread = null;
/* 12 */   private byte helpNum = 0;
/* 13 */   private byte mainFormNum = 0;
/*    */ 
/*    */   
/*    */   public MenuHelp(MainMenu mainMenu) {
/* 17 */     this.mainMenu = mainMenu;
/*    */     
/* 19 */     setFullScreenMode(true);
/*    */     
/* 21 */     this.thread = new Thread(this);
/* 22 */     this.thread.start();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void paint(Graphics g) {
/* 27 */     g.drawImage(ResInit.mainFormImage[this.mainFormNum], 0, 0, 20);
/* 28 */     g.drawImage(ResInit.helpImage[this.helpNum], 0, 0, 20);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void keyPressed(int key) {
/* 34 */     this.mainMenu.playSound();
/*    */     
/* 36 */     switch (key) {
/*    */       case -3:
/*    */       case -1:
/* 39 */         this.helpNum = (byte)(this.helpNum - 1);
/*    */         break;
/*    */       case -4:
/*    */       case -2:
/* 43 */         this.helpNum = (byte)(this.helpNum + 1);
/*    */         break;
/*    */       case -7:
/* 46 */         this.helpNum = 0;
/* 47 */         this.thread = null;
/* 48 */         MainMID.display.setCurrent((Displayable)this.mainMenu);
/* 49 */         this.mainMenu = null;
/*    */         break;
/*    */     } 
/*    */ 
/*    */     
/* 54 */     if (this.helpNum < 0) {
/* 55 */       this.helpNum = (byte)(this.helpNum + 3);
/*    */     } else {
/* 57 */       this.helpNum = (byte)(this.helpNum % 3);
/* 58 */     }  repaint();
/*    */   }
/*    */   
/*    */   public void run() {
/*    */     while (true) {
/*    */       try {
/* 64 */         Thread.sleep(300L);
/* 65 */       } catch (InterruptedException e) {
/* 66 */         e.printStackTrace();
/*    */       } 
/*    */       
/* 69 */       this.mainFormNum = (byte)(this.mainFormNum + 1);
/* 70 */       this.mainFormNum = (byte)(this.mainFormNum % 4);
/* 71 */       repaint();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\menu\MenuHelp.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */