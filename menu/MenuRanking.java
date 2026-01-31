/*     */ package menu;
/*     */ import javax.microedition.lcdui.Canvas;
/*     */ import javax.microedition.lcdui.Graphics;
/*     */ import resource.RMS;
/*     */ import resource.ResInit;
/*     */ import start.MainMID;
/*     */ 
/*     */ public class MenuRanking extends Canvas implements Runnable {
/*   9 */   private Thread thread = null;
/*  10 */   private MainMenu mainMenu = null;
/*  11 */   private byte mainFormNum = 0;
/*     */   
/*     */   public MenuRanking(MainMenu mainMenu) {
/*  14 */     this.mainMenu = mainMenu;
/*     */     
/*  16 */     setFullScreenMode(true);
/*     */ 
/*     */     
/*  19 */     this.thread = new Thread(this);
/*  20 */     this.thread.start();
/*     */   }
/*     */   
/*     */   protected void paint(Graphics g) {
/*  24 */     g.drawImage(ResInit.mainFormImage[this.mainFormNum], 0, 0, 20);
/*  25 */     showRanking(g);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void keyPressed(int key) {
/*  30 */     this.mainMenu.playSound();
/*     */     
/*  32 */     if (key == -7) {
/*  33 */       this.thread = null;
/*  34 */       MainMID.display.setCurrent((Displayable)this.mainMenu);
/*  35 */       this.mainMenu = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void run() {
/*     */     while (true) {
/*     */       try {
/*  42 */         Thread.sleep(300L);
/*  43 */       } catch (InterruptedException e) {
/*  44 */         e.printStackTrace();
/*     */       } 
/*  46 */       this.mainFormNum = (byte)(this.mainFormNum + 1);
/*  47 */       this.mainFormNum = (byte)(this.mainFormNum % 4);
/*  48 */       repaint();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void showRanking(Graphics g) {
/*  54 */     short y = 89;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  59 */     RMS.readScoreData();
/*  60 */     RMS.closeRMS();
/*     */     
/*  62 */     g.drawImage(ResInit.rankingImage, 0, 0, 20);
/*  63 */     for (byte i = 0; i < 11; i = (byte)(i + 1)) {
/*  64 */       byte level = (byte)(RMS.gSaveData[i][0] / 10);
/*  65 */       byte name = (byte)(RMS.gSaveData[i][0] - level * 10);
/*  66 */       int loadScore = RMS.gSaveData[i][1];
/*  67 */       String str = int2string(loadScore);
/*     */       
/*  69 */       if (i == 0 && level > 0) {
/*  70 */         g.drawImage(ResInit.levelImage[level - 1], 148, 56, 20);
/*  71 */         drawString((short)130, (short)81, str, 2, g);
/*  72 */         g.drawImage(ResInit.characterImage[name], 180, 56, 20);
/*  73 */       } else if (i == 0) {
/*  74 */         g.drawImage(ResInit.otherImage[8], 154, 60, 20);
/*  75 */         g.drawImage(ResInit.otherImage[8], 154, 81, 20);
/*     */       } 
/*     */       
/*  78 */       if (level > 0 && i > 0) {
/*  79 */         g.drawImage(ResInit.levelImage[level - 1], 56, y + 1, 20);
/*  80 */         g.drawImage(ResInit.characterImage[name], 88, y + 1, 20);
/*  81 */         if (i == RMS.lastScoreIndex - 1)
/*  82 */         { drawString((short)140, (short)(y + 5), str, 2, g); }
/*     */         else
/*  84 */         { drawString((short)140, (short)(y + 5), str, 1, g); } 
/*  85 */       } else if (i > 0) {
/*  86 */         g.drawImage(ResInit.otherImage[7], 60, 95 + i * 18, 20);
/*  87 */         g.drawImage(ResInit.otherImage[7], 92, 95 + i * 18, 20);
/*  88 */         g.drawImage(ResInit.otherImage[7], 160, 95 + i * 18, 20);
/*     */       } 
/*     */       
/*  91 */       y = (short)(y + 18);
/*     */     } 
/*     */   }
/*     */   
/*     */   String int2string(int value) {
/*  96 */     String str = String.valueOf(value);
/*  97 */     int len = str.length();
/*  98 */     if (len < 7)
/*  99 */       for (int i = 0; i < 7 - len; i++) {
/* 100 */         str = "0" + str;
/*     */       } 
/* 102 */     return str;
/*     */   }
/*     */   
/*     */   void drawString(short x1, short y1, String num, int mode, Graphics g) {
/* 106 */     int lx = x1, ly = y1;
/*     */     
/* 108 */     int y = 0;
/* 109 */     int w = 8;
/* 110 */     int h = 7;
/* 111 */     for (int j = 0; j < num.length(); j++) {
/* 112 */       int x = (short)((num.charAt(j) - 48) * w);
/* 113 */       if (1 == mode) {
/* 114 */         g.drawRegion(ResInit.numberImage[1], x, y, w, h, 0, lx, ly, 20);
/*     */       } else {
/* 116 */         g.drawRegion(ResInit.numberImage[2], x, y, w, h, 0, lx, ly, 20);
/*     */       } 
/* 118 */       lx += w + 2;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\menu\MenuRanking.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */