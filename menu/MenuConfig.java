/*     */ package menu;
/*     */ import javax.microedition.lcdui.Canvas;
/*     */ import javax.microedition.lcdui.Graphics;
/*     */ import resource.RMS;
/*     */ import resource.ResInit;
/*     */ import start.MainMID;
/*     */ 
/*     */ public class MenuConfig extends Canvas implements Runnable {
/*   9 */   private MainMenu mainMenu = null;
/*  10 */   private Thread thread = null;
/*     */   
/*  12 */   private byte configNum = 0;
/*  13 */   private byte mainFormNum = 0;
/*  14 */   private byte[] configTempValue = new byte[3];
/*     */   
/*     */   private boolean showFlag = true;
/*     */   private int tmp;
/*     */   
/*     */   public MenuConfig(MainMenu mainMenu) {
/*  20 */     this.mainMenu = mainMenu;
/*     */ 
/*     */ 
/*     */     
/*  24 */     this.configTempValue[0] = RMS.gConfigData[0];
/*  25 */     this.configTempValue[1] = RMS.gConfigData[1];
/*  26 */     this.configTempValue[2] = RMS.gConfigData[2];
/*     */     
/*  28 */     setFullScreenMode(true);
/*     */ 
/*     */     
/*  31 */     this.thread = new Thread(this);
/*  32 */     this.thread.start();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void paint(Graphics g) {
/*  39 */     g.drawImage(ResInit.mainFormImage[this.mainFormNum], 0, 0, 20);
/*  40 */     g.drawImage(ResInit.configImage[0], (MainMenu.screenWidth - 240) / 2, (MainMenu.screenHeight - 180) / 2, 
/*  41 */         20);
/*  42 */     if (this.configNum < 3) {
/*  43 */       g.drawImage(ResInit.configNumImage[this.configNum], 34, 29 * this.configNum + MainMenu.screenHeight / 2 - 47, 
/*  44 */           20);
/*     */     } else {
/*  46 */       g.drawImage(ResInit.configNumImage[3], 96, (MainMenu.screenHeight - 180) / 2 + 130, 20);
/*     */     } 
/*     */     
/*  49 */     if (this.configTempValue[0] == -1) {
/*  50 */       g.drawImage(ResInit.configImage[1], 125, (MainMenu.screenHeight - 180) / 2 + 46, 20);
/*     */     } else {
/*     */       
/*  53 */       g.drawImage(ResInit.configImage[1], 167, (MainMenu.screenHeight - 180) / 2 + 46, 20);
/*     */     } 
/*     */     
/*  56 */     if (this.configTempValue[1] == -1) {
/*  57 */       g.drawImage(ResInit.configImage[1], 125, (MainMenu.screenHeight - 180) / 2 + 76, 20);
/*     */     } else {
/*     */       
/*  60 */       g.drawImage(ResInit.configImage[1], 167, (MainMenu.screenHeight - 180) / 2 + 76, 20);
/*     */     } 
/*     */     
/*  63 */     this.tmp = 7 * this.configTempValue[2];
/*  64 */     if (this.tmp > 68)
/*  65 */       this.tmp = 68; 
/*  66 */     g.drawRegion(ResInit.configImage[2], 0, 0, this.tmp, 8, 0, 130, MainMenu.screenHeight / 2 + 19, 20);
/*     */ 
/*     */     
/*  69 */     if (!this.showFlag) {
/*  70 */       if (this.configNum == 0) {
/*  71 */         if (this.configTempValue[0] == -1) {
/*  72 */           g.drawImage(ResInit.configImage[3], 125, (MainMenu.screenHeight - 180) / 2 + 46, 20);
/*     */         } else {
/*     */           
/*  75 */           g.drawImage(ResInit.configImage[3], 167, (MainMenu.screenHeight - 180) / 2 + 46, 20);
/*     */         } 
/*  77 */       } else if (this.configNum == 1) {
/*  78 */         if (this.configTempValue[1] == -1) {
/*  79 */           g.drawImage(ResInit.configImage[3], 125, (MainMenu.screenHeight - 180) / 2 + 76, 20);
/*     */         } else {
/*     */           
/*  82 */           g.drawImage(ResInit.configImage[3], 167, (MainMenu.screenHeight - 180) / 2 + 76, 20);
/*     */         } 
/*  84 */       } else if (this.configNum == 2) {
/*  85 */         g.drawRegion(ResInit.configImage[2], 0, 0, 68, 8, 0, 130, MainMenu.screenHeight / 2 + 19, 20);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void keyPressed(int key) {
/*  94 */     this.mainMenu.playSound();
/*     */     
/*  96 */     switch (key) {
/*     */       case -1:
/*  98 */         this.configNum = (byte)(this.configNum - 1);
/*     */         break;
/*     */       case -2:
/* 101 */         this.configNum = (byte)(this.configNum + 1);
/*     */         break;
/*     */       case -3:
/* 104 */         if (this.configNum == 2) {
/* 105 */           if (this.configTempValue[2] > 1) {
/* 106 */             this.configTempValue[2] = (byte)(this.configTempValue[2] - 1);
/*     */           }
/*     */           break;
/*     */         } 
/*     */       case -4:
/* 111 */         if (this.configNum < 2) {
/* 112 */           this.configTempValue[this.configNum] = (byte)-this.configTempValue[this.configNum]; break;
/* 113 */         }  if (this.configNum == 2 && this.configTempValue[2] < 10) {
/* 114 */           this.configTempValue[2] = (byte)(this.configTempValue[2] + 1);
/*     */         }
/*     */         break;
/*     */       case -5:
/* 118 */         RMS.setConfigData(this.configTempValue);
/* 119 */         RMS.closeRMS();
/* 120 */         if (this.configTempValue[1] == -1 && this.mainMenu.menuSound == null) {
/* 121 */           this.mainMenu.loadSound(true);
/* 122 */         } else if (this.configTempValue[1] == 1 && this.mainMenu.menuSound != null) {
/* 123 */           this.mainMenu.loadSound(false);
/*     */         } 
/* 125 */         if (this.configTempValue[1] == -1) {
/* 126 */           this.mainMenu.setVolume(this.configTempValue[2] * 10);
/*     */         }
/*     */       case -7:
/* 129 */         this.configNum = 0;
/* 130 */         this.thread = null;
/* 131 */         MainMID.display.setCurrent((Displayable)this.mainMenu);
/* 132 */         this.mainMenu = null;
/*     */         break;
/*     */     } 
/*     */ 
/*     */     
/* 137 */     if (this.configNum < 0) {
/* 138 */       this.configNum = (byte)(this.configNum + 4);
/*     */     } else {
/* 140 */       this.configNum = (byte)(this.configNum % 4);
/* 141 */     }  repaint();
/*     */   }
/*     */ 
/*     */   
/*     */   public void run() {
/*     */     while (true) {
/*     */       try {
/* 148 */         Thread.sleep(300L);
/* 149 */       } catch (InterruptedException e) {
/* 150 */         e.printStackTrace();
/*     */       } 
/*     */       
/* 153 */       this.showFlag = !this.showFlag;
/* 154 */       this.mainFormNum = (byte)(this.mainFormNum + 1);
/* 155 */       this.mainFormNum = (byte)(this.mainFormNum % 4);
/* 156 */       repaint();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\menu\MenuConfig.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */