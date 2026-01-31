/*     */ package menu;
/*     */ import game.SelectPlayer;
/*     */ import java.io.IOException;
/*     */ import javax.microedition.lcdui.Displayable;
/*     */ import javax.microedition.lcdui.Graphics;
/*     */ import javax.microedition.media.Manager;
/*     */ import javax.microedition.media.MediaException;
/*     */ import javax.microedition.media.control.VolumeControl;
/*     */ import resource.RMS;
/*     */ import resource.ResInit;
/*     */ import start.MainMID;
/*     */ 
/*     */ public class MainMenu extends Canvas implements Runnable {
/*     */   public static short screenWidth;
/*  15 */   public static short screenX = 0; public static short screenHeight; public static short screenY = 0;
/*     */   
/*     */   public static MainMID midlet;
/*  18 */   private Thread thread = null;
/*     */   
/*  20 */   private MenuConfig menuConfig = null;
/*  21 */   private MenuRanking menuRanking = null;
/*  22 */   private MenuHelp menuHelp = null;
/*  23 */   private SelectPlayer selectPlayer = null;
/*  24 */   public Player[] menuSound = null;
/*  25 */   private VolumeControl vc = null;
/*  26 */   private InputStream is = null;
/*     */   
/*  28 */   private byte menuNum = 0;
/*  29 */   private byte mainFormNum = 0;
/*     */ 
/*     */   
/*     */   private boolean isPicLoaded = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public MainMenu(MainMID midlet) {
/*  37 */     init(midlet);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MainMenu(MainMID midlet, Display display) {
/*  43 */     init(midlet);
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(MainMID midlet) {
/*  48 */     MainMenu.midlet = midlet;
/*     */ 
/*     */     
/*  51 */     if (getWidth() < 240) {
/*  52 */       screenWidth = (short)getWidth();
/*  53 */       screenHeight = (short)getHeight();
/*     */     } else {
/*  55 */       screenWidth = 240;
/*  56 */       screenHeight = 320;
/*     */     } 
/*     */ 
/*     */     
/*  60 */     ResInit.loadPicInit();
/*  61 */     RMS.readConfigData();
/*  62 */     RMS.closeRMS();
/*  63 */     if (RMS.gConfigData[1] == -1) {
/*  64 */       loadSound(true);
/*     */     }
/*     */     
/*  67 */     setFullScreenMode(true);
/*  68 */     MainMID.display.setCurrent((Displayable)this);
/*     */ 
/*     */     
/*  71 */     this.thread = new Thread(this);
/*  72 */     this.thread.start();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadSound(boolean isLoad) {
/*  78 */     if (!isLoad) {
/*  79 */       if (this.menuSound != null) {
/*  80 */         for (int i = 0; i < 2; i++) {
/*  81 */           if (this.menuSound[i].getState() == 400) {
/*     */             try {
/*  83 */               this.menuSound[i].stop();
/*  84 */             } catch (MediaException e) {
/*  85 */               e.printStackTrace();
/*     */             } 
/*     */           }
/*  88 */           this.menuSound[i].deallocate();
/*  89 */           this.menuSound[i].close();
/*  90 */           this.menuSound[i] = null;
/*     */         } 
/*  92 */         this.menuSound = null;
/*  93 */         System.gc();
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/*  98 */     if (this.menuSound != null) {
/*     */       return;
/*     */     }
/*     */     
/* 102 */     this.menuSound = new Player[2];
/*     */     try {
/* 104 */       this.is = getClass().getResourceAsStream("/sound/0MenuSelect.wav");
/* 105 */       this.menuSound[1] = Manager.createPlayer(this.is, "audio/x-wav");
/* 106 */       this.menuSound[1].realize();
/* 107 */       this.is = getClass().getResourceAsStream("/sound/13MenuMusic.wav");
/* 108 */       this.menuSound[0] = Manager.createPlayer(this.is, "audio/x-wav");
/* 109 */       this.menuSound[0].realize();
/* 110 */       this.is = null;
/* 111 */     } catch (IOException e) {
/* 112 */       e.printStackTrace();
/* 113 */     } catch (MediaException e) {
/* 114 */       e.printStackTrace();
/*     */     } 
/* 116 */     setVolume(RMS.gConfigData[2] * 10);
/*     */     
/*     */     try {
/* 119 */       this.menuSound[0].setLoopCount(-1);
/* 120 */       this.menuSound[0].start();
/* 121 */     } catch (MediaException e) {
/* 122 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void playSound() {
/* 128 */     if (this.menuSound == null || this.menuSound[1].getState() == 400) {
/*     */       return;
/*     */     }
/*     */     try {
/* 132 */       this.menuSound[1].start();
/* 133 */     } catch (MediaException e) {
/* 134 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVolume(int volume) {
/* 141 */     this.vc = null;
/* 142 */     for (int i = 0; i < 2; i++) {
/* 143 */       this.vc = (VolumeControl)this.menuSound[i].getControl("VolumeControl");
/* 144 */       this.vc.setLevel(volume);
/*     */     } 
/* 146 */     this.vc = null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void paint(Graphics g) {
/* 151 */     if (!this.isPicLoaded) {
/* 152 */       g.drawImage(ResInit.otherImage[1], 0, 0, 20);
/* 153 */       g.drawImage(ResInit.otherImage[2], screenWidth - ResInit.otherImage[2].getWidth(), screenHeight - 
/* 154 */           ResInit.otherImage[2].getHeight(), 20);
/*     */       return;
/*     */     } 
/* 157 */     g.drawImage(ResInit.mainFormImage[this.mainFormNum], 0, 0, 20);
/* 158 */     g.drawImage(ResInit.titleImage, (screenWidth - 190) / 2, 25, 20);
/* 159 */     g.drawImage(ResInit.menuImage[this.menuNum], (screenWidth - 100) / 2, (screenHeight + 82 - 150) / 2, 20);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void keyPressed(int key) {
/* 167 */     if (!this.isPicLoaded) {
/*     */       return;
/*     */     }
/*     */     
/* 171 */     playSound();
/*     */ 
/*     */     
/* 174 */     switch (key) {
/*     */       case -3:
/*     */       case -1:
/* 177 */         this.menuNum = (byte)(this.menuNum - 1);
/*     */         break;
/*     */       case -4:
/*     */       case -2:
/* 181 */         this.menuNum = (byte)(this.menuNum + 1);
/*     */         break;
/*     */       
/*     */       case -5:
/* 185 */         dealSelection(this.menuNum);
/*     */         break;
/*     */       case -7:
/* 188 */         midlet.exit();
/*     */         break;
/*     */     } 
/*     */ 
/*     */     
/* 193 */     if (this.menuNum < 0) {
/* 194 */       this.menuNum = (byte)(this.menuNum + 5);
/*     */     } else {
/* 196 */       this.menuNum = (byte)(this.menuNum % 5);
/* 197 */     }  repaint();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void dealSelection(int selected) {
/* 203 */     switch (selected) {
/*     */       case 0:
/* 205 */         this.selectPlayer = null;
/* 206 */         this.selectPlayer = new SelectPlayer(this);
/* 207 */         MainMID.display.setCurrent((Displayable)this.selectPlayer);
/*     */         break;
/*     */       
/*     */       case 1:
/* 211 */         this.menuConfig = null;
/* 212 */         this.menuConfig = new MenuConfig(this);
/* 213 */         MainMID.display.setCurrent((Displayable)this.menuConfig);
/*     */         break;
/*     */       case 2:
/* 216 */         this.menuRanking = null;
/* 217 */         this.menuRanking = new MenuRanking(this);
/* 218 */         MainMID.display.setCurrent((Displayable)this.menuRanking);
/*     */         break;
/*     */       case 3:
/* 221 */         this.menuHelp = null;
/* 222 */         this.menuHelp = new MenuHelp(this);
/* 223 */         MainMID.display.setCurrent((Displayable)this.menuHelp);
/*     */         break;
/*     */       case 4:
/* 226 */         midlet.exit();
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/* 236 */     ResInit.loadMenuPic(false);
/* 237 */     this.isPicLoaded = true;
/*     */     
/* 239 */     while (this.isPicLoaded) {
/*     */       try {
/* 241 */         Thread.sleep(300L);
/* 242 */       } catch (InterruptedException e) {
/* 243 */         e.printStackTrace();
/*     */       } 
/* 245 */       this.mainFormNum = (byte)(this.mainFormNum + 1);
/* 246 */       this.mainFormNum = (byte)(this.mainFormNum % 4);
/* 247 */       repaint();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\menu\MainMenu.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */