/*    */ package game;
/*    */ import javax.microedition.lcdui.Canvas;
/*    */ import javax.microedition.lcdui.Displayable;
/*    */ import javax.microedition.lcdui.Graphics;
/*    */ import menu.MainMenu;
/*    */ import resource.ResInit;
/*    */ import start.MainMID;
/*    */ 
/*    */ public class SelectPlayer extends Canvas implements Runnable {
/* 10 */   private Thread thread = null;
/* 11 */   private MainMenu mainMenu = null;
/*    */   
/*    */   private GameCanvas firstStage;
/* 14 */   private int playerNum = 0;
/* 15 */   private int mainFormNum = 0;
/* 16 */   private int selectFrameNum = 3;
/*    */   private boolean isLoadGame = false;
/*    */   
/*    */   public SelectPlayer(MainMenu mainMenu) {
/* 20 */     this.mainMenu = mainMenu;
/*    */     
/* 22 */     setFullScreenMode(true);
/*    */     
/* 24 */     this.thread = new Thread(this);
/* 25 */     this.thread.start();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void paint(Graphics g) {
/* 30 */     if (this.isLoadGame) {
/* 31 */       g.drawImage(ResInit.otherImage[1], 0, 0, 20);
/* 32 */       g.drawImage(ResInit.otherImage[2], MainMenu.screenWidth - ResInit.otherImage[2].getWidth(), 
/* 33 */           MainMenu.screenHeight - ResInit.otherImage[2].getHeight(), 20);
/*    */       return;
/*    */     } 
/* 36 */     g.drawImage(ResInit.mainFormImage[this.mainFormNum], 0, 0, 20);
/* 37 */     g.drawImage(ResInit.playerSelectImage[this.playerNum], (getWidth() - 224) / 2, (getHeight() - 154) / 2, 
/* 38 */         20);
/* 39 */     g.drawImage(ResInit.playerSelectImage[this.selectFrameNum], getWidth() / 2 - 20 + 42 * this.playerNum, 
/* 40 */         getHeight() / 2 + 42, 20);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void keyPressed(int key) {
/* 46 */     this.mainMenu.playSound();
/*    */     
/* 48 */     switch (key) {
/*    */       case -3:
/*    */       case -1:
/* 51 */         this.playerNum--;
/*    */         break;
/*    */       case -4:
/*    */       case -2:
/* 55 */         this.playerNum++;
/*    */         break;
/*    */       case -5:
/* 58 */         this.isLoadGame = true;
/* 59 */         repaint();
/* 60 */         serviceRepaints();
/* 61 */         if (this.firstStage != null)
/* 62 */           this.firstStage = null; 
/* 63 */         this.firstStage = new GameCanvas(this.mainMenu, this, (byte)this.playerNum);
/* 64 */         this.mainMenu.loadSound(false);
/* 65 */         MainMID.display.setCurrent((Displayable)this.firstStage);
/* 66 */         this.thread = null;
/*    */         break;
/*    */       case -7:
/* 69 */         MainMID.display.setCurrent((Displayable)this.mainMenu);
/*    */         break;
/*    */     } 
/* 72 */     if (this.playerNum < 0) {
/* 73 */       this.playerNum += 3;
/*    */     } else {
/* 75 */       this.playerNum %= 3;
/* 76 */     }  repaint();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void run() {
/*    */     while (true) {
/*    */       try {
/* 84 */         Thread.sleep(300L);
/* 85 */       } catch (InterruptedException e) {
/* 86 */         e.printStackTrace();
/*    */       } 
/* 88 */       if (this.selectFrameNum == 3) {
/* 89 */         this.selectFrameNum = 4;
/*    */       } else {
/* 91 */         this.selectFrameNum = 3;
/* 92 */       }  this.mainFormNum++;
/* 93 */       this.mainFormNum %= 4;
/* 94 */       repaint();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\game\SelectPlayer.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */