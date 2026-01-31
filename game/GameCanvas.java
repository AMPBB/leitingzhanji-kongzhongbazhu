/*      */ package game;
/*      */ 
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.util.Random;
/*      */ import javax.microedition.lcdui.Canvas;
/*      */ import javax.microedition.lcdui.Displayable;
/*      */ import javax.microedition.lcdui.Graphics;
/*      */ import javax.microedition.lcdui.Image;
/*      */ import javax.microedition.media.Manager;
/*      */ import javax.microedition.media.MediaException;
/*      */ import javax.microedition.media.Player;
/*      */ import javax.microedition.media.control.VolumeControl;
/*      */ import menu.MainMenu;
/*      */ import resource.RMS;
/*      */ import resource.ResInit;
/*      */ import start.MainMID;
/*      */ 
/*      */ public class GameCanvas extends Canvas implements Runnable {
/*      */   private static final byte KEY_UP = 1;
/*      */   private static final byte KEY_DOWN = 0;
/*      */   private static final byte KEY_LEFT = 2;
/*      */   private static final byte KEY_RIGHT = 3;
/*      */   private static final byte KEY_FIRE = 4;
/*      */   private static final byte KEY_BOMB = 5;
/*      */   private static final byte KEY_EXIT = 6;
/*      */   private static final byte ITEM_BOMB1 = 1;
/*      */   private static final byte ITEM_BOMB2 = 2;
/*   29 */   private static final short[] backGroundHeight = new short[] { 2000, 2100, 2100, 986, 1746 }; private static final byte ITEM_BOMB3 = 3; private static final byte ITEM_BOMB4 = 4; private static final byte ITEM_SMALLSCORE = 5; private static final byte ITEM_BIGSCORE = 6; private static final byte ITEM_BULLET = 7; private static final byte ITEM_MAXBULLET = 8; private static final byte ITEM_MISSILE_S = 9; private static final byte ITEM_MISSILE_M = 10; private static final byte ITEM_DESTROYBULLETS = 11; private static final byte ITEM_LIFE1 = 12; private static final byte ITEM_LIFE2 = 13; private static final byte ITEM_LIFE3 = 14; private static final byte DIRECTION_UP = 0; private static final byte DIRECTION_DOWN = 1; private static final byte DIRECTION_LEFT = 2; private static final byte DIRECTION_RIGHT = 3; private static final byte DIRECTION_LEFTUP = 4;
/*      */   private static final byte DIRECTION_RIGHTUP = 5;
/*      */   private static final byte DIRECTION_LEFTDOWN = 6;
/*      */   private static final byte DIRECTION_RIGHTDOWN = 7;
/*      */   private static final byte Secret_AUTOFIRE = 0;
/*      */   private static final byte Secret_MAXFIRE = 1;
/*      */   private static final byte Secret_MAXBOMB = 2;
/*      */   private static final byte Secret_MAXLIFE = 3;
/*      */   private static final byte Secret_CONTINUE = 4;
/*      */   private static final byte Secret_DOUBLESCORE = 5;
/*      */   private static final byte Secret_UNBEATABLE = 6;
/*      */   private static final byte sreenScrollSpeed = 2;
/*      */   private static final byte showLifeX = 6;
/*      */   private static final byte showLifeY = 6;
/*      */   private static final byte showBombX = 6;
/*      */   private static final byte showBombY = 16;
/*      */   private static final short showScoreX = 170;
/*      */   private static final short showScoreY = 10;
/*      */   private static final byte stageMax = 5;
/*      */   private static final byte enemyMax = 5;
/*      */   private static final byte bulletMax = 100;
/*      */   private static final byte missileMax = 4;
/*      */   private static final byte explodeMax = 30;
/*      */   private static final byte itemMax = 6;
/*      */   private static final byte bombMax = 6;
/*      */   private static final byte lifeMax = 6;
/*      */   private static final byte missileWidthS = 8;
/*      */   private static final byte missileHeightS = 8;
/*      */   private static final byte missileWidthM = 6;
/*      */   private static final byte missileHeightM = 28;
/*      */   private static final byte missileTypeS = 2;
/*      */   private static final byte missileTypeM = 1;
/*      */   private static final byte enemyTypeMax = 46;
/*      */   private static final short enemyRevolve = 45;
/*      */   private static final short bossType = 200;
/*      */   private static final short bossStartNum = 47;
/*      */   private static final byte bulletTypeMax = 21;
/*      */   private static final byte laserType = 21;
/*      */   private static final byte laserDelay = 20;
/*      */   private static final byte itemRateMax = 20;
/*      */   private static final byte explodePlayerTypeMax = 8;
/*      */   private static final byte bombType1 = 1;
/*      */   private static final byte bombType2 = 2;
/*      */   private static final byte bombType3 = 3;
/*      */   private static final byte bombType4 = 4;
/*      */   private static final byte bossBulletMax = 8;
/*      */   private static final byte stageEnemyTypeMax = 15;
/*   76 */   private Thread thread = null;
/*   77 */   private MainMenu mainMenu = null;
/*   78 */   private Random random = null;
/*      */ 
/*      */   
/*   81 */   private static final byte[] playerSize = new byte[] { 26, 32, 30, 28, 30, 28 };
/*      */   
/*   83 */   public static final short[][] playerData = new short[][] { { 1, 106, 320, 5, 3, 3, 1 }, { 2, 105, 320, 4, 3, 3, 1
/*   84 */       }, { 3, 105, 320, 6, 3, 3, 1 } };
/*      */   
/*   86 */   private static final byte[] enemyPic = new byte[] { 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 
/*   87 */       3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 12, 6, 3, 3, 3, 3, 3 };
/*   88 */   private static final short[] enemySize = new short[] { 28, 23, 24, 28, 24, 28, 30, 26, 26, 30, 26, 30, 38, 28, 28, 38, 28, 38, 
/*   89 */       42, 28, 28, 42, 28, 42, 34, 21, 22, 34, 22, 34, 32, 27, 34, 36, 34, 36, 38, 44, 38, 44, 74, 31, 58, 40, 58, 
/*   90 */       40, 56, 31, 94, 29, 74, 36, 90, 35, 82, 32, 54, 39, 94, 28, 84, 32, 62, 42, 62, 42, 70, 36, 42, 59, 42, 59, 
/*   91 */       74, 34, 62, 32, 56, 31, 84, 35, 70, 40, 68, 45, 54, 28, 46, 24, 38, 30, 38, 53, 128, 64, 112, 80, 206, 60, 
/*   92 */       152, 62, 170, 53 };
/*   93 */   public static final short[][] enemyData = new short[][] { 
/*   94 */       { 1, 4, 1, 5, 12, 156, 38, 2, 4, 3
/*   95 */       }, { 2, 2, -3, 100, 15, 168, 41, 2, 4, 3
/*   96 */       }, { 3, 2, 3, 100, 12, 158, 40, 2, 4, 3
/*   97 */       }, { 4, 4, 1, 5, 20, 166, 38, 2, 5, 3
/*   98 */       }, { 5, 2, -2, 100, 25, 168, 35, 2, 5, 3
/*   99 */       }, { 6, 2, 2, 100, 20, 156, 35, 2, 5, 3 }, { 
/*  100 */         7, 3, 1, 5, 28, 1, 1, 146, 41, 2, 6, 4
/*  101 */       }, { 8, 1, -3, 100, 22, 138, 36, 2, 6, 4
/*  102 */       }, { 9, 1, 3, 100, 22, 156, 37, 2, 6, 4 }, { 
/*  103 */         10, 4, 1, 5, 25, 1, 1, 166, 35, 2, 7, 4
/*      */       }, 
/*  105 */       { 11, 2, -2, 100, 33, 168, 37, 2, 7, 4
/*  106 */       }, { 12, 2, 2, 100, 25, 158, 39, 2, 7, 4 }, { 
/*  107 */         13, 2, 1, 5, 20, 1, 1, 148, 40, 2, 8, 3
/*  108 */       }, { 14, 2, -3, 100, 15, 150, 41, 2, 8, 3
/*  109 */       }, { 15, 2, 3, 100, 15, 136, 37, 2, 8, 3
/*  110 */       }, { 16, 3, 1, 5, 26, 158, 36, 2, 6, 3
/*  111 */       }, { 17, 1, -3, 100, 25, 166, 35, 2, 6, 4
/*  112 */       }, { 18, 1, 3, 100, 25, 168, 42, 2, 6, 4 }, { 
/*  113 */         19, 3, 1, -1, -2, 5, 22, 198, 40, 3, 14, 5 }, { 
/*  114 */         20, 3, 1, -1, 2, 5, 18, 188, 42, 3, 14, 5 }, 
/*      */       { 
/*  116 */         21, 3, 1, 3, 100, 1, 1, 282, 45, 3, 15, 4
/*  117 */       }, { 22, 1, 140, 150, 382, 55, 4, 16, 7 }, { 
/*  118 */         23, 1, 1, 2, 45, 160, -1, 1, 383, 52, 4, 17, 8 }, { 
/*  119 */         24, 2, 1, 3, 120, 1, 1, 369, 54, 3, 11, 6
/*  120 */       }, { 25, 4, 150, 200, 595, 56, 4, 10, 7 }, { 
/*  121 */         26, 2, 1, 3, 200, 1, 1, 478, 52, 3, 14, 4
/*  122 */       }, { 27, 4, 140, 220, 498, 58, 4, 17, 7 }, { 
/*  123 */         28, 4, 1, 3, 180, 1, 1, 462, 52, 4, 16, 8 }, { 
/*  124 */         29, 4, 1, 3, 80, 1, 1, 290, 46, 3, 6, 5 }, { 
/*  125 */         30, 2, 1, 3, 200, 1, 1, 488, 48, 4, 12, 7 }, 
/*      */       { 
/*  127 */         31, 3, 1, 3, 260, 1, 1, 580, 62, 5, 13, 8 }, { 
/*  128 */         32, 1, 1, 2, 50, 250, -1, 1, 552, 52, 5, 9, 7 }, { 
/*  129 */         33, 3, 1, 3, 250, 1, 1, 593, 54, 5, 16, 8 }, { 
/*  130 */         34, 1, 1, 2, 48, 300, -1, 1, 758, 56, 5, 17, 7
/*  131 */       }, { 35, 4, 130, 200, 486, 48, 4, 11, 8 }, { 
/*  132 */         36, 4, 1, 2, 44, 160, -1, 1, 396, 52, 5, 10, 7 }, { 
/*  133 */         37, 3, 1, 3, 280, 1, 1, 786, 61, 5, 16, 8 }, { 
/*  134 */         38, 4, 1, 3, 80, 1, 1, 286, 44, 4, 7, 7 }, { 
/*  135 */         39, 4, 1, 3, 80, 1, 1, 298, 46, 4, 15, 7 }, { 
/*  136 */         40, 3, 1, 3, 200, 1, 1, 656, 43, 5, 17, 8 }, 
/*      */       { 
/*  138 */         41, 4, 1, 3, 200, 1, 1, 631, 53, 5, 12, 7 }, { 
/*  139 */         42, 4, 1, 3, 150, 1, 1, 428, 61, 5, 13, 8 }, { 
/*  140 */         43, 4, 1, 2, 120, 1, 1, 366, 46, 4, 7, 5 }, { 
/*  141 */         44, 3, 1, 2, 100, 1, 1, 356, 37, 3, 6, 6
/*  142 */       }, { 45, 4, 1, 6, 15, 388, 42, 3, 11, 5
/*  143 */       }, { 46, 3, 1, 6, 15, 366, 41, 3, 15, 6
/*      */       }, { 
/*  145 */         201, 1, 50, 2, 2, 60, 5000, 170, 6688, 40, 8 }, { 
/*  146 */         202, 1, 50, 2, 2, 60, 5000, 170, 6686, 40, 8 }, { 
/*  147 */         203, 1, 50, 2, 2, 60, 5000, 170, 6886, 40, 8 }, { 
/*  148 */         204, 1, 50, 2, 2, 60, 7000, 170, 8888, 40, 8 }, { 
/*  149 */         205, 1, 50, 2, 2, 60, 9000, 170, 9999, 40, 8 } };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  265 */   private static final byte[] itemPic = new byte[] { 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2 };
/*  266 */   private static final byte[] itemSize = new byte[] { 16, 17, 16, 17, 16, 17, 16, 17, 16, 17, 16, 17, 16, 17, 16, 17, 16, 17, 
/*  267 */       16, 17, 16, 17, 16, 17, 16, 17, 16, 17 };
/*  268 */   private static final byte[] gGetItemsList = new byte[] { 5, 5, 5, 6, 
/*  269 */       6, 6, 7, 7, 8, 1, 2, 3, 
/*  270 */       4, 12, 9, 9, 10, 10, 
/*  271 */       11, 11 };
/*      */   
/*  273 */   public static final byte[] bulletPic = new byte[] { 2, 3, 3, 1, 4, 2, 2, 2, 4, 4, 4, 4, 4, 4, 4, 2, 2, 2, 2, 2, 2 };
/*  274 */   private static final short[] bulletSize = new short[] { 7, 22, 9, 20, 2, 20, 8, 8, 10, 8, 8, 8, 8, 8, 8, 8, 14, 13, 14, 13, 10, 
/*  275 */       9, 10, 9, 10, 9, 8, 8, 8, 8, 12, 12, 12, 12, 16, 16, 16, 16, 16, 16, 8, 320 };
/*      */   
/*  277 */   private static final byte[] bombPic = new byte[] { 6, 1, 4, 4 };
/*  278 */   private static final short[] bombSize = new short[] { 92, 104, 240, 64, 52, 109, 60, 60 };
/*  279 */   private static final byte[][] bombData = new byte[][] { { 1, 10 }, { 2, 20 }, { 3, 15
/*  280 */       }, { 4, 15 } };
/*      */   
/*  282 */   private static final byte[] explodePic = new byte[] { 4, 4, 6, 5, 6, 6, 6, 6 };
/*  283 */   private static final byte[] explodeSize = new byte[] { 14, 12, 14, 12, 40, 40, 50, 40, 42, 32, 42, 32, 42, 42, 42, 42 };
/*      */   
/*  285 */   private static final short[][] playerBulletData = new short[][] { 
/*  286 */       { 0, 9, -2, -23
/*  287 */       }, { 1, 3, -20
/*  288 */       }, { 1, 15, -20
/*  289 */       }, { 1, 3, -1, -20
/*  290 */       }, { 0, 9, -7, -25
/*  291 */       }, { 1, 15, 1, -20
/*  292 */       }, { 1, -1, -20
/*  293 */       }, { 0, 4, -25
/*  294 */       }, { 0, 14, -25
/*  295 */       }, { 1, 18, 1, -20 }, 
/*  296 */       { 0, 1, -2, -23
/*  297 */       }, { 1, 5, -2, -1, -24
/*  298 */       }, { 0, 9, -28
/*  299 */       }, { 1, 13, -2, 1, -24
/*  300 */       }, { 0, 17, 2, -23
/*      */       },
/*  302 */       { 1, 10, -23
/*  303 */       }, { 1, 4, -23
/*  304 */       }, { 1, 15, -23
/*  305 */       }, { 0, 4, -1, -23
/*  306 */       }, { 1, 10, -30 }, 
/*  307 */       { 2, 15, 1, -23
/*  308 */       }, { 0, 1, -1, -23 }, { 1, 5, -30
/*  309 */       }, { 1, 14, -30
/*  310 */       }, { 2, 18, 1, -23
/*  311 */       }, { 0, 1, -1, -23 }, { 0, 3, -27 }, { 1, 10, 2, -33
/*  312 */       }, { 2, 16, -27
/*  313 */       }, { 2, 17, 1, -23
/*      */       }, 
/*  315 */       { 1, 14, -5, -23
/*  316 */       }, { 2, 6, -23
/*  317 */       }, { 2, 22, -23
/*  318 */       }, { 2, 4, 1, -23 }, { 1, 14, -5, -30
/*  319 */       }, { 2, 24, 1, -23
/*  320 */       }, { 2, 2, 1, -23 }, { 1, 10, -5, -30 }, { 1, 18, -5, -30
/*  321 */       }, { 2, 26, 1, -23 }, 
/*  322 */       { 2, -2, -2, -23 }, { 1, 4, -5, -30 }, { 1, 14, -2, -30 }, { 1, 24, -5, -30
/*  323 */       }, { 2, 31, -2, -23 } };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  360 */   private static final byte[][][] bossBullet = new byte[][][] {
/*  361 */       { { 13, 3, 17, 35 }, { 3, 2, 11, 35 }, { 13, 4, 20, 45 }, { 21, 6, 21, 33 }, { 2, 4, 10, 28
/*  362 */         }, { 13, 6, 6, 36 }, { 3, 3, 19, 44 }, { 16, 6, 16, 28
/*      */         }
/*  364 */       }, { { 3, 2, 18, 36 }, { 22, 6, 21, 25 }, { 13, 4, 17, 34 }, { 2, 4, 20, 46 }, { 16, 6, 12, 38
/*  365 */         }, { 21, 6, 21, 28 }, { 3, 3, 19, 44 }, { 12, 5, 17, 26
/*      */         }
/*  367 */       }, { { 13, 3, 19, 37 }, { 3, 2, 13, 33 }, { 16, 6, 10, 45 }, { 22, 6, 21, 28 }, { 3, 3, 16, 48
/*  368 */         }, { 13, 4, 20, 34 }, { 16, 6, 9, 46 }, { 3, 2, 13, 28
/*      */         }
/*  370 */       }, { { 3, 2, 16, 30 }, { 13, 3, 20, 30 }, { 3, 3, 11, 40 }, { 22, 6, 21, 20 }, { 16, 6, 10, 35
/*  371 */         }, { 13, 4, 6, 30 }, { 3, 3, 19, 45 }, { 12, 5, 17, 20
/*      */         }
/*  373 */       }, { { 3, 4, 16, 20 }, { 13, 6, 20, 25 }, { 3, 4, 11, 30 }, { 23, 6, 21, 20 }, { 16, 6, 10, 35
/*  374 */         }, { 13, 5, 6, 25 }, { 3, 5, 19, 20 }, { 12, 6, 17, 25 } } }; private static final byte bb_type = 0;
/*      */   private static final byte bb_maxNum = 1;
/*      */   private static final byte bb_bulletType = 2;
/*      */   private static final byte bb_nextDelay = 3;
/*  378 */   private static final short[][][] bossShootPoint = new short[][][] {
/*  379 */       { { 22, 46 }, { 102, 46 }, { 60, 64 }, { 40, 40 }, { 84, 40 }, { 62, 62
/*  380 */         } }, { { 20, 60 }, { 88, 60 }, { 52, 70 }, { 10, 36 }, { 96, 36 }, { 52, 72
/*  381 */         } }, { { 48, 48 }, { 150, 48 }, { 98, 55 }, { 60, 50 }, { 142, 50 }, { 98, 58
/*  382 */         } }, { { 48, 30 }, { 102, 30 }, { 74, 52 }, { 62, 40 }, { 84, 40 }, { 74, 52
/*  383 */         } }, { { 38, 38 }, { 126, 38 }, { 82, 48 }, { 72, 18 }, { 90, 18 }, { 80, 48 } }
/*      */     };
/*      */   
/*  386 */   public static final byte[][] stageEnemy = new byte[][] {
/*      */       { 
/*  388 */         1, 2, 4, 38, 44, 19, 39, 22, 45, 26, 46, 25, 43, 36, 40
/*      */       }, { 
/*  390 */         5, 2, 4, 24, 29, 27, 46, 21, 23, 39, 45, 30, 28, 33, 35
/*      */       }, { 
/*  392 */         6, 4, 3, 43, 20, 39, 23, 31, 45, 34, 38, 46, 37, 32, 41
/*      */       }, { 
/*  394 */         19, 45, 20, 46, 19, 45, 20, 46, 19, 45, 20, 46, 19, 45, 20
/*      */       }, { 
/*  396 */         46, 44, 43, 22, 20, 39, 23, 31, 45, 34, 38, 46, 37, 32, 41 }
/*      */     };
/*  398 */   private static final byte[] bulletSpeedSL = new byte[] { -2, 1, -2, 2, -1, 2, -1, 3, 3, 1, 3, 1, 2, 2, 2, 2, 1 };
/*  399 */   private static final byte[] bulletSpeedSG = new byte[] { -1, 4, 4, 1, 4 };
/*  400 */   private static final byte[] bulletSpeedMissile = new byte[] { 0, -7, -3, -7, -5, -5, -7, -3, -7, -7, 3, -5, 5, -3, 7, 7, 
/*  401 */       3, 7, 5, 5, 7, 3, 7, 7, -3, 5, -5, 3, -7 };
/*  402 */   private static final byte[] bulletSpeedToPlayer = new byte[] { 0, 2, 1, 2, 1, 1, 2, 1, 2, 1, 2, 1, 2, 2, -1, 2, -1, 2, -2, 
/*  403 */       1, -2, 1, -2, -3, -1, -3, -1, -1, -2, -1, -2, -1, -2, -1, -2, -3, 1, -2, 1, -1, 1, -1, 1, -1, 3 };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  409 */   private static final byte[][] playerBulletFloorNum = new byte[][] { { 1, 2, 3, 4, 5 }, { 1, 2, 3, 4, 5, 15
/*  410 */       }, { 1, 2, 3, 4, 5, 30 } };
/*  411 */   private static final byte[][] playerBulletFloorPower = new byte[][] { { 6, 6, 5, 4, 4 }, { 13, 11, 8, 7, 6 }, { 11, 6, 6, 6, 5 } };
/*      */   
/*  413 */   private static final byte[] enemyBulletToFront = new byte[] { 0, 4, -1, 4, 1, 4, -1, 4, 4, 1, 4, -1, 4, 4, 1, 4, 
/*  414 */       -2, 3, -1, 4, 4, 1, 4, 2, 3, -2, 3, -1, 4, 4, 1, 4, 2, 3 };
/*      */   
/*  416 */   private static final int[] scoreLevel = new int[] { 5000, 20000, 50000, 120000, 200000, 300000, 350000, 400000, 450000, 
/*  417 */       500000, 600000, 650000, 700000, 750000, 800000, 850000, 900000, 950000, 1000000, 1050000, 1100000, 1150000, 
/*  418 */       1200000, 1250000, 1300000 };
/*      */ 
/*      */ 
/*      */   
/*      */   private byte gGameSecretNum;
/*      */ 
/*      */   
/*  425 */   private boolean[] gKey_State = new boolean[7];
/*      */   
/*      */   private short gBackgroundHeight;
/*      */   private short gTempDelay;
/*      */   private byte gBombDelay;
/*      */   private byte gMission;
/*      */   private boolean gIsMissionComplete;
/*      */   private int gGameScore;
/*      */   private short gScreenMove;
/*      */   private short gBackgroundOffset;
/*  435 */   private byte gGamePause = 0;
/*      */   
/*      */   private boolean gIsGameOver;
/*      */   
/*      */   private boolean gIsGameFinished;
/*      */   
/*      */   private boolean gIsSaved;
/*      */   private byte gCorrespondMission;
/*      */   private byte gContinueNum;
/*      */   private boolean gIsEnableEnemy;
/*      */   private byte gEnemyCount;
/*      */   private short gAppearEnemyCount;
/*      */   private byte gBulletCount;
/*      */   private byte gExplodeCount;
/*      */   private byte gItemCount;
/*      */   private byte gMissileCount;
/*      */   private byte gCurrentMissileMax;
/*      */   private byte gMissileType;
/*      */   private byte gPlayerInit;
/*      */   private boolean gIsPlayerDestroyed;
/*      */   private byte gApearEnemyType;
/*      */   private boolean gIsBossAppear;
/*      */   private byte gBossIndex;
/*      */   private byte gBossMoveAction;
/*      */   private boolean gBossInitDirect;
/*      */   private byte gBossBulletDirect1;
/*      */   private byte gBossBulletDirect2;
/*      */   private byte gBossBulletDirect3;
/*      */   private byte gBossMoveDownRange;
/*      */   private byte gBossMoveUpRange;
/*      */   private byte gBossBulletSequenceMax;
/*      */   private byte gBossBulletNum;
/*      */   private short gBossShootDelay;
/*      */   private byte gFireDelay;
/*      */   private byte gOtherTypeBomb;
/*      */   private byte gSelectedPlayer;
/*      */   private RectArea gSrcRect;
/*      */   private Player[] gameSound;
/*      */   private InputStream is;
/*      */   private PlayerPlane gPlayer;
/*      */   private static final byte pl_type = 0;
/*      */   private static final byte pl_x = 1;
/*      */   private static final byte pl_y = 2;
/*      */   private static final byte pl_speed = 3;
/*      */   private static final byte pl_life = 4;
/*      */   private static final byte pl_bomb = 5;
/*      */   private static final byte pl_picid = 6;
/*      */   private static final byte pl_power = 7;
/*  483 */   private EnemyPlane[] gEnemy = new EnemyPlane[5];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  491 */   private short[][] gBullet = new short[100][6]; private static final byte bu_type = 0; private static final byte bu_picid = 1; private static final byte bu_x = 2;
/*      */   private static final byte bu_y = 3;
/*      */   private static final byte bu_speedx = 4;
/*      */   private static final byte bu_speedy = 5;
/*  495 */   private short[][] gMissile = new short[4][7]; private static final byte mi_type = 0; private static final byte mi_aimid = 1; private static final byte mi_x = 2;
/*      */   private static final byte mi_y = 3;
/*      */   private static final byte mi_speedx = 4;
/*      */   private static final byte mi_speedy = 5;
/*      */   private static final byte mi_power = 6;
/*  500 */   private short[][] gExplode = new short[30][4];
/*  501 */   private static byte ex_type = 0; private static byte ex_x = 1; private static byte ex_y = 2; private static byte ex_picid = 3;
/*      */   
/*  503 */   private short[][] gItem = new short[6][6];
/*  504 */   private static byte it_type = 0; private static byte it_x = 1; private static byte it_y = 2; private static byte it_picid = 3; private static byte it_speedx = 4; private static byte it_speedy = 5;
/*      */   
/*  506 */   private short[] gBomb = new short[5];
/*  507 */   private static byte bo_type = 0; private static byte bo_x = 1; private static byte bo_y = 2; private static byte bo_picid = 3; private static byte bo_power = 4;
/*      */ 
/*      */ 
/*      */   
/*      */   private static final byte sp_x = 0;
/*      */ 
/*      */ 
/*      */   
/*      */   private static final byte sp_y = 1;
/*      */ 
/*      */ 
/*      */   
/*  519 */   private byte[] gBombType = new byte[6];
/*      */   private boolean gIsBombing;
/*  521 */   private boolean[] gShoot_SL = new boolean[5];
/*  522 */   private byte[] gShootNum_SL = new byte[5];
/*      */ 
/*      */   
/*      */   private boolean gIsPlayerFire;
/*      */ 
/*      */   
/*      */   private byte gGameDifficulty;
/*      */ 
/*      */   
/*      */   private boolean gIsLoadGame;
/*      */ 
/*      */   
/*      */   private short tmpIdx;
/*      */   
/*      */   private boolean isThreadAlive = true;
/*      */   
/*  538 */   private VolumeControl vc = null;
/*      */   
/*      */   public GameCanvas(MainMenu mainMenu, SelectPlayer selectPlayer, byte gSelectedPlayer) {
/*  541 */     this.mainMenu = mainMenu;
/*  542 */     this.gSelectedPlayer = gSelectedPlayer;
/*      */ 
/*      */ 
/*      */     
/*  546 */     this.gGameDifficulty = RMS.gConfigData[0];
/*      */     
/*  548 */     selectPlayer = null;
/*      */ 
/*      */ 
/*      */     
/*  552 */     for (int i = 0; i < 5; i++) {
/*  553 */       this.gEnemy[i] = null;
/*  554 */       this.gEnemy[i] = new EnemyPlane();
/*      */     } 
/*      */     
/*  557 */     this.gameSound = null;
/*  558 */     this.is = null;
/*  559 */     this.gPlayer = null;
/*  560 */     this.gPlayer = new PlayerPlane();
/*  561 */     this.gSrcRect = null;
/*  562 */     this.gSrcRect = new RectArea();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  569 */     this.random = new Random();
/*      */     
/*  571 */     setFullScreenMode(true);
/*  572 */     gameInit();
/*  573 */     stageInit();
/*  574 */     driveObjects();
/*      */ 
/*      */     
/*  577 */     this.thread = new Thread(this);
/*  578 */     this.thread.start();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void gameInit() {
/*  592 */     ResInit.loadMenuPic(true);
/*  593 */     ResInit.gamePicInit(this.gSelectedPlayer, false);
/*  594 */     if (RMS.gConfigData[1] == -1) {
/*  595 */       this.mainMenu.loadSound(false);
/*  596 */       loadSound(true);
/*  597 */       setVolume(RMS.gConfigData[2] * 10);
/*  598 */       playSound(12);
/*      */     } 
/*      */ 
/*      */     
/*  602 */     this.gIsSaved = false;
/*  603 */     this.gContinueNum = 3;
/*  604 */     this.gIsGameFinished = false;
/*  605 */     this.gIsPlayerFire = false;
/*  606 */     this.gMission = 1;
/*  607 */     this.gGameScore = 0;
/*  608 */     this.gMissileType = 0;
/*  609 */     this.gCurrentMissileMax = 0;
/*  610 */     this.gOtherTypeBomb = 0;
/*  611 */     this.gGameSecretNum = -1;
/*      */     
/*  613 */     this.gPlayer.setValue((byte)playerData[this.gSelectedPlayer][0], playerData[this.gSelectedPlayer][1], 
/*  614 */         playerData[this.gSelectedPlayer][2], (byte)playerData[this.gSelectedPlayer][3], 
/*  615 */         (byte)playerData[this.gSelectedPlayer][4], (byte)playerData[this.gSelectedPlayer][5], 
/*  616 */         (byte)playerData[this.gSelectedPlayer][6], (byte)playerData[this.gSelectedPlayer][7]);
/*  617 */     if (this.gGameSecretNum == 2)
/*  618 */       this.gPlayer.bomb = 6; 
/*  619 */     if (this.gGameSecretNum == 3)
/*  620 */       this.gPlayer.life = 6; 
/*      */     int ii;
/*  622 */     for (ii = 0; ii < this.gPlayer.bomb; ii++) {
/*  623 */       this.gBombType[ii] = this.gPlayer.type;
/*      */     }
/*      */ 
/*      */     
/*  627 */     for (ii = 0; ii < 7; ii++) {
/*  628 */       this.gKey_State[ii] = false;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void stageInit() {
/*  635 */     this.gGamePause = 0;
/*  636 */     this.gIsMissionComplete = false;
/*  637 */     this.gTempDelay = 0;
/*  638 */     this.gBombDelay = 0;
/*  639 */     this.gIsEnableEnemy = false;
/*  640 */     this.gIsGameOver = false;
/*  641 */     this.gIsBombing = false;
/*  642 */     this.gIsBossAppear = false;
/*  643 */     this.gBossInitDirect = true;
/*  644 */     this.gBossIndex = -1;
/*  645 */     this.gPlayerInit = 1;
/*  646 */     this.gScreenMove = 1;
/*  647 */     this.gBackgroundOffset = 0;
/*  648 */     this.gEnemyCount = 0;
/*  649 */     this.gBulletCount = 0;
/*  650 */     this.gExplodeCount = 0;
/*  651 */     this.gItemCount = 0;
/*  652 */     this.gAppearEnemyCount = 0;
/*  653 */     this.gMissileCount = 0;
/*  654 */     this.gBossBulletSequenceMax = 0;
/*  655 */     this.gBossBulletNum = 0;
/*  656 */     this.gBossShootDelay = 0;
/*  657 */     this.gFireDelay = 0;
/*  658 */     this.gApearEnemyType = 1;
/*  659 */     this.gIsPlayerDestroyed = false;
/*      */     
/*  661 */     this.gBossBulletDirect1 = (byte)getRand(3);
/*  662 */     this.gBossBulletDirect2 = (byte)getRand(3);
/*  663 */     this.gBossBulletDirect3 = (byte)getRand(3);
/*      */     
/*  665 */     if (this.gMission == 1)
/*  666 */     { this.gCorrespondMission = (byte)(this.gSelectedPlayer + 1); }
/*  667 */     else if (this.gMission == 2)
/*  668 */     { if (this.gSelectedPlayer == 0)
/*  669 */       { this.gCorrespondMission = 2; }
/*  670 */       else if (this.gSelectedPlayer == 1)
/*  671 */       { this.gCorrespondMission = 3; }
/*      */       else
/*  673 */       { this.gCorrespondMission = 1; }  }
/*  674 */     else if (this.gMission == 3)
/*  675 */     { this.gCorrespondMission = 4; }
/*  676 */     else if (this.gMission == 4)
/*  677 */     { if (this.gSelectedPlayer == 0) {
/*  678 */         this.gCorrespondMission = 3;
/*  679 */       } else if (this.gSelectedPlayer == 1) {
/*  680 */         this.gCorrespondMission = 1;
/*      */       } else {
/*  682 */         this.gCorrespondMission = 2;
/*      */       }  }
/*  684 */     else { this.gCorrespondMission = this.gMission; }
/*      */ 
/*      */     
/*  687 */     if (this.gMission > 1) {
/*  688 */       this.gIsLoadGame = true;
/*  689 */       repaint();
/*  690 */       serviceRepaints();
/*  691 */       ResInit.loadStagePic(this.gCorrespondMission - 1, true);
/*  692 */       System.gc();
/*      */     } 
/*  694 */     ResInit.loadStagePic(this.gCorrespondMission, false);
/*      */     
/*  696 */     if (ResInit.BackgroundImage[this.gCorrespondMission - 1].getHeight() != backGroundHeight[this.gCorrespondMission - 1]) {
/*  697 */       backGroundHeight[this.gCorrespondMission - 1] = 
/*  698 */         (short)ResInit.BackgroundImage[this.gCorrespondMission - 1].getHeight();
/*      */     }
/*  700 */     this.gBackgroundHeight = backGroundHeight[this.gCorrespondMission - 1];
/*      */     
/*  702 */     this.gBossMoveDownRange = 40;
/*  703 */     this.gBossMoveUpRange = 20;
/*      */ 
/*      */     
/*  706 */     for (int i = 0; i < 5; i++)
/*      */     {
/*  708 */       this.gEnemy[i].setValue((short)0);
/*      */     }
/*      */     
/*      */     int jj;
/*  712 */     for (jj = 0; jj < 100; jj++) {
/*  713 */       for (int j = 0; j < 6; j++) {
/*  714 */         this.gBullet[jj][j] = 0;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  719 */     for (jj = 0; jj < 4; jj++) {
/*  720 */       for (int j = 0; j < 7; j++) {
/*  721 */         this.gMissile[jj][j] = 0;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  726 */     for (jj = 0; jj < 30; jj++) {
/*  727 */       for (int j = 0; j < 4; j++) {
/*  728 */         this.gExplode[jj][j] = 0;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  733 */     for (jj = 0; jj < 6; jj++) {
/*  734 */       for (int j = 0; j < 6; j++) {
/*  735 */         this.gItem[jj][j] = 0;
/*      */       }
/*      */     } 
/*      */     
/*      */     int ii;
/*  740 */     for (ii = 0; ii < 5; ii++) {
/*  741 */       this.gShoot_SL[ii] = false;
/*      */     }
/*      */ 
/*      */     
/*  745 */     for (ii = 0; ii < 5; ii++) {
/*  746 */       this.gShootNum_SL[ii] = 0;
/*      */     }
/*      */     
/*  749 */     this.gPlayer.x = 105;
/*  750 */     this.gPlayer.y = 319;
/*      */     
/*  752 */     System.gc();
/*      */   }
/*      */   
/*      */   protected void paint(Graphics g) {
/*  756 */     if (this.gIsLoadGame) {
/*  757 */       gameDrawImage(ResInit.otherImage[1], 0, 0, g);
/*  758 */       g.drawImage(ResInit.otherImage[2], MainMenu.screenWidth - ResInit.otherImage[2].getWidth(), 
/*  759 */           MainMenu.screenHeight - ResInit.otherImage[2].getHeight(), 20);
/*  760 */       this.gIsLoadGame = false;
/*      */       
/*      */       return;
/*      */     } 
/*  764 */     if (this.gGamePause != 0) {
/*  765 */       g.drawImage(ResInit.pauseImage[this.gGamePause - 1], 
/*  766 */           MainMenu.screenWidth - ResInit.pauseImage[this.gGamePause - 1].getWidth() >> 1, 
/*  767 */           MainMenu.screenHeight - ResInit.pauseImage[this.gGamePause - 1].getHeight() >> 1, 20);
/*      */     } else {
/*      */       
/*  770 */       driveGameScreen(g);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void hideNotify() {
/*  776 */     this.gGamePause = 1;
/*  777 */     if (this.gameSound != null && this.gameSound[12].getState() == 400) {
/*      */       try {
/*  779 */         this.gameSound[12].deallocate();
/*  780 */         this.gameSound[12].stop();
/*      */       }
/*  782 */       catch (MediaException e) {
/*  783 */         e.printStackTrace();
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void keyPressed(int key) {
/*  791 */     if (this.gIsGameFinished && key != -7) {
/*      */       return;
/*      */     }
/*  794 */     switch (getGameAction(key)) {
/*      */       case 2:
/*  796 */         this.gKey_State[2] = true;
/*      */         break;
/*      */       case 5:
/*  799 */         this.gKey_State[3] = true;
/*      */         break;
/*      */       case 1:
/*  802 */         this.gKey_State[1] = true;
/*      */         break;
/*      */       case 6:
/*  805 */         this.gKey_State[0] = true;
/*      */         break;
/*      */       case 8:
/*  808 */         this.gKey_State[4] = true;
/*  809 */         this.gFireDelay = 2;
/*      */         break;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  815 */     switch (key) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 42:
/*  823 */         if (this.gGameSecretNum == 0) {
/*  824 */           this.gKey_State[4] = false;
/*  825 */           this.gGameSecretNum = -1;
/*  826 */           this.gFireDelay = 2; break;
/*      */         } 
/*  828 */         this.gGameSecretNum = 0;
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 48:
/*      */       case 51:
/*  839 */         this.gKey_State[5] = true;
/*      */         break;
/*      */       case -4:
/*      */       case -3:
/*      */       case -2:
/*      */       case -1:
/*  845 */         if (this.gGamePause == 1) {
/*  846 */           this.gGamePause = 2; break;
/*  847 */         }  if (this.gGamePause == 2)
/*  848 */           this.gGamePause = 1; 
/*      */         break;
/*      */       case -5:
/*  851 */         if (this.gGamePause != 0) {
/*      */           
/*  853 */           if (this.gGamePause == 1) {
/*  854 */             this.gGamePause = 0;
/*  855 */             if (this.gameSound != null && 
/*  856 */               this.gameSound[12].getState() != 400)
/*      */               try {
/*  858 */                 this.gameSound[12].start();
/*  859 */               } catch (MediaException e) {
/*  860 */                 e.printStackTrace();
/*      */               }  
/*      */             break;
/*      */           } 
/*  864 */           closeGameCanvas();
/*      */         } 
/*      */         break;
/*      */       
/*      */       case -6:
/*  869 */         this.gKey_State[5] = true;
/*      */         break;
/*      */       case -7:
/*  872 */         if (this.gIsGameFinished) {
/*  873 */           closeGameCanvas(); break;
/*  874 */         }  if (this.gIsGameOver) {
/*  875 */           this.gIsGameFinished = true; break;
/*      */         } 
/*  877 */         if (this.gGamePause > 0) {
/*  878 */           this.gGamePause = 0; break;
/*      */         } 
/*  880 */         this.gGamePause = 1;
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void keyReleased(int key) {
/*  908 */     switch (getGameAction(key)) {
/*      */       case 2:
/*  910 */         this.gKey_State[2] = false;
/*      */         break;
/*      */       case 5:
/*  913 */         this.gKey_State[3] = false;
/*      */         break;
/*      */       case 1:
/*  916 */         this.gKey_State[1] = false;
/*      */         break;
/*      */       case 6:
/*  919 */         this.gKey_State[0] = false;
/*      */         break;
/*      */       case 8:
/*  922 */         if (this.gGameSecretNum != 0) {
/*  923 */           this.gKey_State[4] = false;
/*      */         }
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void run() {
/*  932 */     while (this.isThreadAlive) {
/*  933 */       if (this.gGamePause == 0) {
/*  934 */         driveObjects();
/*      */       }
/*  936 */       repaint();
/*      */       try {
/*  938 */         Thread.sleep(30L);
/*  939 */       } catch (InterruptedException e) {
/*  940 */         e.printStackTrace();
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void driveObjects() {
/*  970 */     if (this.gGameSecretNum == 0 && !this.gIsGameOver) {
/*  971 */       this.gKey_State[4] = true;
/*      */     }
/*  973 */     makeEnemy();
/*  974 */     makeBoss();
/*  975 */     dealEnemyState();
/*      */     
/*  977 */     dealBossState();
/*  978 */     dealPlayerState();
/*      */     
/*  980 */     dealBullet();
/*  981 */     dealItems();
/*  982 */     dealBomb();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void driveGameScreen(Graphics g) {
/* 1004 */     showBackScreen(g);
/* 1005 */     showBoss(g);
/* 1006 */     showEnemy(g);
/* 1007 */     showBomb(g);
/* 1008 */     showPlayer(g);
/* 1009 */     showItems(g);
/*      */     
/* 1011 */     showBullet(g);
/* 1012 */     showExplode(g);
/* 1013 */     showActiveLife(g);
/* 1014 */     showActiveBomb(g);
/* 1015 */     showActiveScore(g);
/* 1016 */     showMissionInfo(g);
/* 1017 */     showGameOver(g);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeEnemy() {
/* 1026 */     this.gScreenMove = (short)(this.gScreenMove + 1);
/*      */ 
/*      */     
/* 1029 */     if (!this.gIsEnableEnemy) {
/*      */       return;
/*      */     }
/* 1032 */     if (this.gScreenMove % 10 == 0) {
/* 1033 */       byte missionBulletNum; short ranVal = getRand(this.gEnemyCount + 1);
/* 1034 */       if (ranVal > 0)
/*      */         return; 
/* 1036 */       short idx = mallocEnemy();
/* 1037 */       if (idx < 0) {
/*      */         return;
/*      */       }
/* 1040 */       makeEnemyInit((byte)idx);
/* 1041 */       this.gAppearEnemyCount = (short)(this.gAppearEnemyCount + 1);
/*      */       
/* 1043 */       if (this.gAppearEnemyCount > this.gApearEnemyType) {
/* 1044 */         if ((this.gApearEnemyType < 15 && this.gMission != 3) || (this.gApearEnemyType < 10 && this.gMission == 3)) {
/* 1045 */           this.gApearEnemyType = (byte)(this.gApearEnemyType + 1);
/*      */         } else {
/* 1047 */           playSound(3);
/* 1048 */           this.gIsBossAppear = true;
/* 1049 */           this.gIsEnableEnemy = false;
/*      */         } 
/* 1051 */         this.gAppearEnemyCount = 0;
/*      */       } 
/* 1053 */       if (1 == this.gGameDifficulty) {
/*      */         
/* 1055 */         (this.gEnemy[idx]).health = (short)((this.gEnemy[idx]).health + ((this.gEnemy[idx]).health >> 2));
/* 1056 */         (this.gEnemy[idx]).fireDelay = (byte)((this.gEnemy[idx]).fireDelay - 5);
/* 1057 */         (this.gEnemy[idx]).bulletMax = (byte)((this.gEnemy[idx]).bulletMax + 1);
/* 1058 */         (this.gEnemy[idx]).reward = (short)((this.gEnemy[idx]).reward + ((this.gEnemy[idx]).reward >> 1));
/*      */       } 
/* 1060 */       if (1 == this.gMission) {
/* 1061 */         missionBulletNum = -1;
/* 1062 */       } else if (3 == this.gMission || 5 == this.gMission) {
/* 1063 */         missionBulletNum = 1;
/*      */       } else {
/* 1065 */         missionBulletNum = 0;
/* 1066 */       }  if ((this.gEnemy[idx]).bulletMax + missionBulletNum <= 6 && (this.gEnemy[idx]).bulletMax + missionBulletNum >= 1)
/* 1067 */         (this.gEnemy[idx]).bulletMax = (byte)((this.gEnemy[idx]).bulletMax + missionBulletNum); 
/* 1068 */       (this.gEnemy[idx]).colors = (byte)getRand(enemyData[(this.gEnemy[idx]).type - 1][1]);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeEnemyInit(byte i) {
/*      */     byte type;
/* 1090 */     if (this.gMission <= 4) {
/* 1091 */       byte ranValTemp = (byte)getRand(this.gApearEnemyType);
/* 1092 */       type = (byte)(stageEnemy[this.gCorrespondMission - 1][ranValTemp] - 1);
/*      */       
/* 1094 */       if (type < 6) {
/* 1095 */         short ranVal = getRand(5);
/* 1096 */         if (ranVal < 3) {
/* 1097 */           type = (byte)(type * 3);
/* 1098 */         } else if (ranVal == 3) {
/* 1099 */           type = (byte)(type * 3 + 1);
/*      */         } else {
/* 1101 */           type = (byte)(type * 3 + 2);
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       
/* 1106 */       type = (byte)(18 + getRand(28));
/*      */     } 
/*      */     
/* 1109 */     this.gEnemy[i].setValue((byte)enemyData[type][0], (byte)enemyData[type][1], enemyData[type][2], 
/* 1110 */         enemyData[type][3], (byte)enemyData[type][4], (byte)enemyData[type][5], 
/* 1111 */         (byte)enemyData[type][6], enemyData[type][7], enemyData[type][8], 
/* 1112 */         enemyData[type][9], (byte)enemyData[type][10], (byte)enemyData[type][11], 
/* 1113 */         enemyData[type][12], (byte)enemyData[type][13], (byte)enemyData[type][14], 
/* 1114 */         (byte)enemyData[type][15], (byte)enemyData[type][16]);
/*      */     
/* 1116 */     short wide = enemySize[((this.gEnemy[i]).type - 1) * 2];
/* 1117 */     short high = enemySize[((this.gEnemy[i]).type - 1) * 2 + 1];
/*      */     
/* 1119 */     if ((this.gEnemy[i]).x == 1) {
/*      */       
/* 1121 */       if ((this.gEnemy[i]).y == -1) {
/*      */         
/* 1123 */         (this.gEnemy[i]).y = (short)(MainMenu.screenY - high);
/* 1124 */         (this.gEnemy[i]).x = getRand(MainMenu.screenWidth - wide);
/* 1125 */         (this.gEnemy[i]).reward = (short)((this.gEnemy[i]).reward + getRand((this.gEnemy[i]).reward));
/* 1126 */         makeGoods(i);
/*      */         return;
/*      */       } 
/* 1129 */       (this.gEnemy[i]).speedY = (byte)((this.gEnemy[i]).speedY + getRand(2));
/* 1130 */       (this.gEnemy[i]).speedX = (byte)((this.gEnemy[i]).speedX + 2 - getRand(5));
/* 1131 */       (this.gEnemy[i]).y = (short)(MainMenu.screenY - high);
/* 1132 */       (this.gEnemy[i]).x = getRand(MainMenu.screenWidth - wide);
/* 1133 */       if ((this.gEnemy[i]).pauseDelay > 0) {
/* 1134 */         (this.gEnemy[i]).pauseDelay = getRand(180);
/*      */       }
/*      */       
/* 1137 */       if (getRand(2) == 1 && (this.gEnemy[i]).aliveTime >= 0) {
/*      */         
/* 1139 */         short ranVal = getRand(4);
/* 1140 */         if (ranVal == 0) {
/*      */           
/* 1142 */           (this.gEnemy[i]).aliveTime = 0;
/* 1143 */           (this.gEnemy[i]).pauseDelay = 0;
/* 1144 */           (this.gEnemy[i]).offset = 0;
/* 1145 */         } else if (ranVal == 1) {
/*      */           
/* 1147 */           (this.gEnemy[i]).aliveTime = 0;
/* 1148 */           (this.gEnemy[i]).pauseDelay = 0;
/* 1149 */           (this.gEnemy[i]).offset = (byte)(getRand(25) + 25);
/* 1150 */           if ((this.gEnemy[i]).x < MainMenu.screenX || (this.gEnemy[i]).x > MainMenu.screenWidth - wide)
/* 1151 */             (this.gEnemy[i]).offset = 0; 
/* 1152 */         } else if (ranVal == 2) {
/*      */           
/* 1154 */           if ((this.gEnemy[i]).aliveTime > 0)
/* 1155 */             (this.gEnemy[i]).aliveTime = (short)(getRand(80) + 40); 
/* 1156 */           (this.gEnemy[i]).pauseDelay = getRand(180);
/* 1157 */           (this.gEnemy[i]).offset = (byte)(getRand(25) + 25);
/* 1158 */           if ((this.gEnemy[i]).x < MainMenu.screenX || (this.gEnemy[i]).x > MainMenu.screenWidth - wide) {
/* 1159 */             (this.gEnemy[i]).offset = 0;
/*      */           }
/*      */         } else {
/* 1162 */           if ((this.gEnemy[i]).aliveTime > 0)
/* 1163 */             (this.gEnemy[i]).aliveTime = -1; 
/* 1164 */           (this.gEnemy[i]).pauseDelay = getRand(150);
/* 1165 */           (this.gEnemy[i]).offset = (byte)(getRand(25) + 25);
/* 1166 */           if ((this.gEnemy[i]).x < MainMenu.screenX || (this.gEnemy[i]).x > MainMenu.screenWidth - wide) {
/* 1167 */             (this.gEnemy[i]).offset = 0;
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       
/* 1173 */       if ((this.gEnemy[i]).speedX == 0)
/* 1174 */         if (getRand(2) == 1) {
/* 1175 */           (this.gEnemy[i]).speedX = -2;
/*      */         } else {
/* 1177 */           (this.gEnemy[i]).speedX = 2;
/*      */         }  
/* 1179 */       if ((this.gEnemy[i]).speedX > 0) {
/* 1180 */         (this.gEnemy[i]).x = (short)(MainMenu.screenX - wide);
/*      */       } else {
/* 1182 */         (this.gEnemy[i]).x = MainMenu.screenWidth;
/* 1183 */       }  (this.gEnemy[i]).y = getRand(140);
/* 1184 */       if ((this.gEnemy[i]).speedY == 0) {
/* 1185 */         short s = getRand(3);
/* 1186 */         if (s == 1) {
/* 1187 */           (this.gEnemy[i]).speedY = 1;
/* 1188 */         } else if (s == 2) {
/* 1189 */           (this.gEnemy[i]).speedY = -1;
/*      */         } 
/* 1191 */       }  short ranVal = getRand(2);
/* 1192 */       if ((this.gEnemy[i]).offset > 100 && ranVal == 1)
/* 1193 */         (this.gEnemy[i]).offset = 100; 
/* 1194 */       if ((this.gEnemy[i]).offset > 100) {
/* 1195 */         byte ranValTemp = (byte)(((this.gEnemy[i]).offset - 100) * Math.abs((this.gEnemy[i]).speedY));
/* 1196 */         if ((this.gEnemy[i]).y < ranValTemp)
/* 1197 */           (this.gEnemy[i]).y = (short)(ranValTemp + getRand(50)); 
/* 1198 */       } else if ((this.gEnemy[i]).speedY < 0) {
/*      */         
/* 1200 */         byte ranValTemp = (byte)(120 / Math.abs((this.gEnemy[i]).speedX) * Math.abs((this.gEnemy[i]).speedY));
/* 1201 */         if ((this.gEnemy[i]).y < ranValTemp)
/* 1202 */           (this.gEnemy[i]).y = (short)(ranValTemp + getRand(50)); 
/* 1203 */       } else if ((this.gEnemy[i]).speedY > 0) {
/* 1204 */         (this.gEnemy[i]).y = getRand(90);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1209 */     (this.gEnemy[i]).reward = (short)((this.gEnemy[i]).reward + getRand((this.gEnemy[i]).reward));
/* 1210 */     makeGoods(i);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeEnemyBullet(short i) {
/* 1226 */     short[] shootpoint = new short[2];
/*      */ 
/*      */     
/* 1229 */     short bulletNum = (this.gEnemy[i]).bulletMax;
/* 1230 */     short wide = enemySize[((this.gEnemy[i]).type - 1) * 2];
/* 1231 */     if ((this.gEnemy[i]).y <= MainMenu.screenY || (this.gEnemy[i]).y >= MainMenu.screenHeight - 10 || (this.gEnemy[i]).x <= 10 - wide || 
/* 1232 */       (this.gEnemy[i]).x >= MainMenu.screenWidth - 10) {
/*      */       return;
/*      */     }
/*      */     
/*      */     while (true) {
/* 1237 */       if (this.gShoot_SL[i]) {
/*      */         
/* 1239 */         if (this.gScreenMove % 5 == 0) {
/* 1240 */           shootpoint[0] = (short)((enemySize[((this.gEnemy[i]).type - 1) * 2] >> 1) - 4);
/* 1241 */           shootpoint[1] = (short)(enemySize[((this.gEnemy[i]).type - 1) * 2 + 1] - 8);
/* 1242 */           makeBossBullet_SL(i, shootpoint, (this.gEnemy[i]).bulletType);
/* 1243 */           this.gShootNum_SL[i] = (byte)(this.gShootNum_SL[i] + 1);
/* 1244 */           if (this.gShootNum_SL[i] >= bulletNum) {
/* 1245 */             this.gShoot_SL[i] = false;
/* 1246 */             this.gShootNum_SL[i] = 0;
/*      */           } 
/*      */         } 
/*      */         
/*      */         return;
/*      */       } 
/* 1252 */       if ((this.gEnemy[i]).fireDelay == 0)
/*      */         return; 
/* 1254 */       if (this.gScreenMove % (this.gEnemy[i]).fireDelay != 0) {
/*      */         return;
/*      */       }
/* 1257 */       short ranVal = getRand(3);
/* 1258 */       if (bulletNum >= 3 && ranVal == 0) {
/* 1259 */         this.gShoot_SL[i] = true; continue;
/*      */       } 
/*      */       break;
/*      */     } 
/* 1263 */     if (getRand(8 - this.gMission - this.gGameDifficulty) > 0) {
/* 1264 */       bulletNum = (short)(1 + getRand(bulletNum));
/*      */     }
/* 1266 */     short s1 = getRand(4 - this.gGameDifficulty);
/* 1267 */     if (s1 == 0) {
/* 1268 */       makeBulletToPlayer(i, bulletNum, (short)0, (short)0, (byte)0);
/*      */     } else {
/*      */       
/* 1271 */       makeBulletToFront(i, bulletNum, (short)0, (short)0, (byte)0);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeBossBullet(short i) {
/* 1289 */     short[][] shootpoint = new short[3][2];
/*      */     
/* 1291 */     if (this.gBossBulletSequenceMax >= 8) {
/* 1292 */       this.gBossBulletSequenceMax = 0;
/*      */     }
/*      */     
/* 1295 */     if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] < 20) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1307 */       for (int jj = 0; jj < 3; jj++) {
/* 1308 */         for (int ii = 0; ii < 2; ii++) {
/* 1309 */           shootpoint[jj][ii] = bossShootPoint[(this.gEnemy[i]).type - 200 - 1][jj][ii];
/*      */ 
/*      */ 
/*      */         
/*      */         }
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*      */     else {
/*      */ 
/*      */ 
/*      */       
/* 1326 */       for (int jj = 0; jj < 3; jj++) {
/* 1327 */         for (int ii = 0; ii < 2; ii++) {
/* 1328 */           shootpoint[jj][ii] = bossShootPoint[(this.gEnemy[i]).type - 200 - 1][jj + 3][ii];
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 1333 */     switch (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0]) {
/*      */       case 1:
/*      */       case 2:
/*      */       case 3:
/* 1337 */         this.gBossShootDelay = (short)(this.gBossShootDelay + 1);
/* 1338 */         if (this.gBossShootDelay >= bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][3]) {
/* 1339 */           if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] == 1) {
/* 1340 */             makeBossBullet_S(i, shootpoint[2]);
/* 1341 */           } else if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] == 2) {
/* 1342 */             makeBossBullet_S(i, shootpoint[0]);
/* 1343 */             makeBossBullet_S(i, shootpoint[1]);
/*      */           } else {
/* 1345 */             makeBossBullet_S(i, shootpoint[0]);
/* 1346 */             makeBossBullet_S(i, shootpoint[1]);
/* 1347 */             makeBossBullet_S(i, shootpoint[2]);
/*      */           } 
/* 1349 */           this.gBossShootDelay = 0;
/* 1350 */           this.gBossBulletNum = 0;
/* 1351 */           this.gBossBulletSequenceMax = (byte)(this.gBossBulletSequenceMax + 1);
/*      */         } 
/*      */         break;
/*      */       
/*      */       case 11:
/*      */       case 12:
/*      */       case 13:
/* 1358 */         this.gBossShootDelay = (short)(this.gBossShootDelay + 1);
/* 1359 */         if (this.gBossShootDelay >= bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][3]) {
/* 1360 */           if (this.gBossBulletNum < bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][1]) {
/* 1361 */             if (this.gBossShootDelay % 5 == 0) {
/* 1362 */               if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] == 11) {
/* 1363 */                 makeBossBullet_SL(i, shootpoint[2], (byte)0);
/* 1364 */               } else if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] == 12) {
/* 1365 */                 makeBossBullet_SL(i, shootpoint[0], (byte)0);
/* 1366 */                 makeBossBullet_SL(i, shootpoint[1], (byte)0);
/*      */               } else {
/* 1368 */                 makeBossBullet_SL(i, shootpoint[0], (byte)0);
/* 1369 */                 makeBossBullet_SL(i, shootpoint[1], (byte)0);
/* 1370 */                 makeBossBullet_SL(i, shootpoint[2], (byte)0);
/*      */               } 
/* 1372 */               this.gBossBulletNum = (byte)(this.gBossBulletNum + 1);
/*      */             }  break;
/*      */           } 
/* 1375 */           this.gBossShootDelay = 0;
/* 1376 */           this.gBossBulletNum = 0;
/* 1377 */           this.gBossBulletSequenceMax = (byte)(this.gBossBulletSequenceMax + 1);
/*      */         } 
/*      */         break;
/*      */ 
/*      */       
/*      */       case 14:
/*      */       case 15:
/*      */       case 16:
/* 1385 */         this.gBossShootDelay = (short)(this.gBossShootDelay + 1);
/* 1386 */         if (this.gBossShootDelay >= bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][3]) {
/* 1387 */           if (this.gBossBulletNum < bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][1]) {
/* 1388 */             if (this.gBossShootDelay % 5 == 0) {
/* 1389 */               if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] == 14) {
/* 1390 */                 makeBossBullet_SG(i, this.gBossBulletDirect1, shootpoint[2]);
/* 1391 */               } else if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] == 15) {
/* 1392 */                 makeBossBullet_SG(i, this.gBossBulletDirect1, shootpoint[0]);
/* 1393 */                 makeBossBullet_SG(i, this.gBossBulletDirect2, shootpoint[1]);
/*      */               } else {
/* 1395 */                 makeBossBullet_SG(i, this.gBossBulletDirect1, shootpoint[0]);
/* 1396 */                 makeBossBullet_SG(i, this.gBossBulletDirect2, shootpoint[1]);
/* 1397 */                 makeBossBullet_SG(i, this.gBossBulletDirect3, shootpoint[2]);
/*      */               } 
/* 1399 */               this.gBossBulletNum = (byte)(this.gBossBulletNum + 1);
/*      */             }  break;
/*      */           } 
/* 1402 */           this.gBossBulletDirect1 = (byte)getRand(3);
/*      */           
/* 1404 */           if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] >= 15) {
/* 1405 */             this.gBossBulletDirect2 = (byte)getRand(3);
/*      */           }
/* 1407 */           if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] >= 16) {
/* 1408 */             this.gBossBulletDirect3 = (byte)getRand(3);
/*      */           }
/*      */           
/* 1411 */           this.gBossShootDelay = 0;
/* 1412 */           this.gBossBulletNum = 0;
/* 1413 */           this.gBossBulletSequenceMax = (byte)(this.gBossBulletSequenceMax + 1);
/*      */         } 
/*      */         break;
/*      */ 
/*      */       
/*      */       case 21:
/*      */       case 22:
/*      */       case 23:
/* 1421 */         this.gBossShootDelay = (short)(this.gBossShootDelay + 1);
/* 1422 */         if (this.gBossShootDelay >= bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][3]) {
/* 1423 */           if (this.gBossShootDelay < bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][3] + 
/* 1424 */             20) {
/*      */             
/* 1426 */             if (this.gIsBombing)
/*      */               break; 
/* 1428 */             if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] == 21) {
/* 1429 */               makeBossBullet_JG(i, shootpoint[2]); break;
/* 1430 */             }  if (bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][0] == 22) {
/* 1431 */               makeBossBullet_JG(i, shootpoint[0]);
/* 1432 */               makeBossBullet_JG(i, shootpoint[1]); break;
/*      */             } 
/* 1434 */             makeBossBullet_JG(i, shootpoint[0]);
/* 1435 */             makeBossBullet_JG(i, shootpoint[1]);
/* 1436 */             makeBossBullet_JG(i, shootpoint[2]);
/*      */             break;
/*      */           } 
/* 1439 */           this.gBossShootDelay = 0;
/* 1440 */           this.gBossBulletNum = 0;
/* 1441 */           this.gBossBulletSequenceMax = (byte)(this.gBossBulletSequenceMax + 1);
/*      */         } 
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeBossBullet_S(short i, short[] shootpoint) {
/* 1463 */     if (getRand(2) == 1) {
/* 1464 */       makeBulletToPlayer(i, bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][1], 
/* 1465 */           shootpoint[0], shootpoint[1], 
/* 1466 */           bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][2]);
/*      */     } else {
/* 1468 */       makeBulletToFront(i, bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][1], 
/* 1469 */           shootpoint[0], shootpoint[1], 
/* 1470 */           bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][2]);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeBossBullet_SL(short i, short[] shootpoint, byte bullettype) {
/* 1488 */     short idx = mallocBullet();
/* 1489 */     if (idx < 0)
/*      */       return; 
/* 1491 */     if (bullettype == 0) {
/* 1492 */       this.gBullet[idx][0] = bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][2];
/*      */     } else {
/* 1494 */       this.gBullet[idx][0] = bullettype;
/* 1495 */     }  this.gBullet[idx][2] = (short)((this.gEnemy[i]).x + shootpoint[0]);
/* 1496 */     this.gBullet[idx][3] = (short)((this.gEnemy[i]).y + shootpoint[1]);
/* 1497 */     this.gBullet[idx][4] = 0;
/* 1498 */     if (bullettype == 0) {
/* 1499 */       this.gBullet[idx][5] = 5;
/*      */     } else {
/* 1501 */       this.gBullet[idx][5] = 4;
/* 1502 */     }  this.gBullet[idx][1] = getRand(bulletPic[this.gBullet[idx][0] - 1]);
/*      */     
/* 1504 */     if (getRand(2) == 1) {
/* 1505 */       bulletGoToPlayer(idx);
/*      */     } else {
/* 1507 */       this.gBullet[idx][4] = bulletSpeedSL[getRand(9) * 2];
/* 1508 */       this.gBullet[idx][5] = bulletSpeedSL[getRand(9) * 2 + 1];
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeBossBullet_SG(short i, byte direction, short[] shootpoint) {
/* 1526 */     short idx = mallocBullet();
/* 1527 */     if (idx < 0)
/*      */       return; 
/* 1529 */     this.gBullet[idx][0] = bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][2];
/* 1530 */     this.gBullet[idx][2] = (short)((this.gEnemy[i]).x + shootpoint[0]);
/* 1531 */     this.gBullet[idx][3] = (short)((this.gEnemy[i]).y + shootpoint[1]);
/* 1532 */     this.gBullet[idx][1] = getRand(bulletPic[this.gBullet[idx][0] - 1]);
/*      */     
/* 1534 */     this.gBullet[idx][4] = bulletSpeedSG[direction * 2];
/* 1535 */     this.gBullet[idx][5] = bulletSpeedSG[direction * 2 + 1];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeBossBullet_JG(short i, short[] shootpoint) {
/* 1552 */     short idx = mallocBullet();
/* 1553 */     if (idx < 0)
/*      */       return; 
/* 1555 */     this.gBullet[idx][0] = bossBullet[(this.gEnemy[i]).type - 200 - 1][this.gBossBulletSequenceMax][2];
/* 1556 */     this.gBullet[idx][2] = (short)((this.gEnemy[i]).x + shootpoint[0]);
/* 1557 */     this.gBullet[idx][3] = (short)((this.gEnemy[i]).y + shootpoint[1]);
/* 1558 */     this.gBullet[idx][1] = getRand(bulletPic[this.gBullet[idx][0] - 1]);
/*      */ 
/*      */     
/* 1561 */     short wide = bulletSize[(this.gBullet[idx][0] - 1) * 2];
/* 1562 */     short high = bulletSize[(this.gBullet[idx][0] - 1) * 2 + 1];
/* 1563 */     checkHitPlayer(wide, high, (byte)idx);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makePlayerBullet() {
/*      */     byte bulletNum;
/* 1581 */     playSound(this.gSelectedPlayer + 5);
/* 1582 */     if (1 == this.gGameSecretNum) {
/* 1583 */       bulletNum = 4;
/*      */     } else {
/* 1585 */       bulletNum = (byte)(this.gPlayer.power - 1);
/* 1586 */     }  byte bulletNumTemp = bulletNum;
/* 1587 */     short offSet = playerBulletFloorNum[this.gSelectedPlayer][5];
/* 1588 */     for (bulletNumTemp = (byte)(bulletNumTemp - 1); bulletNumTemp > 0;) {
/* 1589 */       offSet = (short)(offSet + playerBulletFloorNum[this.gSelectedPlayer][bulletNumTemp]);
/*      */     }
/* 1591 */     bulletNumTemp = playerBulletFloorNum[this.gSelectedPlayer][bulletNum];
/*      */ 
/*      */     
/* 1594 */     for (bulletNumTemp = (byte)(bulletNumTemp - 1); bulletNumTemp > 0; ) {
/*      */ 
/*      */       
/* 1597 */       short idx = mallocBullet();
/* 1598 */       if (idx < 0) {
/*      */         return;
/*      */       }
/*      */ 
/*      */       
/* 1603 */       for (int ii = 0; ii < 5; ii++) {
/* 1604 */         this.gBullet[idx][ii + 1] = playerBulletData[offSet][ii];
/*      */       }
/* 1606 */       offSet = (short)(offSet + 1);
/*      */       
/* 1608 */       this.gBullet[idx][0] = this.gPlayer.type;
/* 1609 */       this.gBullet[idx][2] = (short)(this.gBullet[idx][2] + this.gPlayer.x);
/* 1610 */       this.gBullet[idx][3] = (short)(this.gBullet[idx][3] + this.gPlayer.y);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeMissile() {
/* 1631 */     for (short i = 0; i < 2; i = (short)(i + 1)) {
/* 1632 */       short idx = mallocMissileBullet();
/* 1633 */       if (idx < 0) {
/*      */         return;
/*      */       }
/* 1636 */       if (i == 0 && (this.gScreenMove & 0x1) == 0) {
/* 1637 */         this.gMissile[idx][2] = (short)(this.gPlayer.x + 20);
/*      */       } else {
/* 1639 */         this.gMissile[idx][2] = (short)(this.gPlayer.x + 6);
/* 1640 */       }  this.gMissile[idx][3] = (short)(this.gPlayer.y + 8);
/* 1641 */       this.gMissile[idx][5] = -7;
/* 1642 */       this.gMissile[idx][4] = 0;
/* 1643 */       if (this.gMissileType == 2) {
/*      */         
/* 1645 */         playSound(9);
/* 1646 */         this.gMissile[idx][0] = 2;
/* 1647 */         this.gMissile[idx][6] = 10;
/* 1648 */         this.gMissile[idx][1] = getAimIndex();
/*      */       } else {
/*      */         
/* 1651 */         playSound(10);
/* 1652 */         this.gMissile[idx][0] = 1;
/* 1653 */         this.gMissile[idx][6] = 18;
/* 1654 */         this.gMissile[idx][5] = 1;
/* 1655 */         this.gMissile[idx][1] = -1;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeGoods(short i) {
/* 1673 */     if ((this.gEnemy[i]).type <= 18)
/* 1674 */     { if (getRand(10) == 0) {
/* 1675 */         (this.gEnemy[i]).item = 5;
/* 1676 */       } else if (this.gPlayer.power == 1 && getRand(10) == 1) {
/* 1677 */         (this.gEnemy[i]).item = 7;
/*      */       }  }
/* 1679 */     else { if (this.gPlayer.power < 3 && getRand(4) == 0) {
/* 1680 */         (this.gEnemy[i]).item = 7;
/*      */         return;
/*      */       } 
/* 1683 */       if (getRand(6) == 0) {
/* 1684 */         (this.gEnemy[i]).item = gGetItemsList[getRand(20)];
/* 1685 */         if (12 == (this.gEnemy[i]).item) {
/* 1686 */           (this.gEnemy[i]).item = (byte)((this.gEnemy[i]).item + this.gSelectedPlayer);
/*      */         }
/*      */       }  }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeBomb() {
/* 1705 */     if (this.gPlayer.bomb > 0) {
/* 1706 */       this.gPlayer.bomb = (byte)(this.gPlayer.bomb - 1);
/* 1707 */       byte type = this.gBombType[this.gPlayer.bomb];
/*      */       
/* 1709 */       for (int ii = 0; ii < 5; ii++) {
/* 1710 */         this.gBomb[ii] = bombData[type - 1][ii];
/*      */       }
/*      */       
/* 1713 */       if (type != 1)
/*      */       {
/* 1715 */         if (type == 2) {
/* 1716 */           this.gBomb[bo_x] = MainMenu.screenX;
/* 1717 */           this.gBomb[bo_y] = MainMenu.screenHeight;
/*      */         } else {
/*      */           
/* 1720 */           this.gBomb[bo_x] = (short)(this.gPlayer.x + (playerSize[this.gSelectedPlayer * 2] >> 1));
/* 1721 */           this.gBomb[bo_y] = (short)(this.gPlayer.y + (playerSize[this.gSelectedPlayer * 2 + 1] >> 1));
/*      */         } 
/*      */       }
/* 1724 */       this.gIsBombing = true;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeBoss() {
/* 1754 */     if (this.gIsBossAppear && this.gBossIndex < 0 && this.gEnemyCount <= 0 && !this.gIsMissionComplete) {
/* 1755 */       short idx = mallocEnemy();
/* 1756 */       if (idx < 0) {
/*      */         return;
/*      */       }
/*      */ 
/*      */       
/* 1761 */       int ttmp = 47 + this.gCorrespondMission - 2;
/* 1762 */       this.gEnemy[idx].setValue(enemyData[ttmp][0], (byte)enemyData[ttmp][1], enemyData[ttmp][2], enemyData[ttmp][3], 
/* 1763 */           (byte)enemyData[ttmp][4], (byte)enemyData[ttmp][5], (byte)enemyData[ttmp][6], 
/* 1764 */           enemyData[ttmp][7], enemyData[ttmp][8], enemyData[ttmp][9], (byte)enemyData[ttmp][10], 
/* 1765 */           (byte)enemyData[ttmp][11], enemyData[ttmp][12], (byte)enemyData[ttmp][13], 
/* 1766 */           (byte)enemyData[ttmp][14], (byte)enemyData[ttmp][15], (byte)enemyData[ttmp][16]);
/*      */ 
/*      */ 
/*      */       
/* 1770 */       (this.gEnemy[idx]).y = (short)-enemySize[(47 + this.gCorrespondMission - 2) * 2 + 1];
/* 1771 */       this.gBossIndex = (byte)idx;
/* 1772 */       this.gBossMoveAction = 1;
/* 1773 */       this.gBossInitDirect = true;
/* 1774 */       if (1 == this.gGameDifficulty) {
/*      */         
/* 1776 */         (this.gEnemy[idx]).health = (short)((this.gEnemy[idx]).health + ((this.gEnemy[idx]).health >> 2));
/* 1777 */         (this.gEnemy[idx]).reward = (short)((this.gEnemy[idx]).reward + ((this.gEnemy[idx]).reward >> 1));
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void createItems(short i) {
/* 1797 */     if ((this.gEnemy[i]).item != 0) {
/* 1798 */       short idx = mallocItems();
/*      */       
/* 1800 */       if (idx >= 0) {
/* 1801 */         this.gItem[idx][it_type] = (this.gEnemy[i]).item;
/* 1802 */         this.gItem[idx][it_x] = (short)((this.gEnemy[i]).x + (enemySize[((this.gEnemy[i]).type - 1) * 2] >> 1) - 15);
/* 1803 */         this.gItem[idx][it_y] = (short)((this.gEnemy[i]).y + (enemySize[((this.gEnemy[i]).type - 1) * 2 + 1] >> 1));
/* 1804 */         this.gItem[idx][it_speedx] = (short)(2 + getRand(3));
/* 1805 */         this.gItem[idx][it_speedy] = 1;
/* 1806 */         this.gItem[idx][it_picid] = 0;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void getItems(short i) {
/*      */     short j;
/* 1826 */     byte type = (byte)this.gItem[i][it_type];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1832 */     playSound(4);
/*      */     
/* 1834 */     switch (type) {
/*      */       case 1:
/*      */       case 2:
/*      */       case 3:
/* 1838 */         getBomb(type);
/*      */         break;
/*      */       case 4:
/* 1841 */         if (!this.gIsBombing) {
/* 1842 */           this.gOtherTypeBomb = 1;
/* 1843 */           this.gIsBombing = true;
/* 1844 */           this.gBombDelay = 0;
/*      */           
/* 1846 */           for (int ii = 0; ii < 5; ii++) {
/* 1847 */             this.gBomb[ii] = bombData[3][ii];
/*      */           }
/*      */           
/* 1850 */           this.gBomb[bo_x] = (short)(this.gPlayer.x + (playerSize[this.gSelectedPlayer * 2] >> 1) - (bombSize[(type - 1) * 2] >> 1));
/* 1851 */           this.gBomb[bo_y] = (short)(this.gPlayer.y + (playerSize[this.gSelectedPlayer * 2 + 1] >> 1) - (bombSize[(type - 1) * 2 + 1] >> 1)); break;
/* 1852 */         }  if (this.gOtherTypeBomb != 0)
/* 1853 */           this.gBombDelay = 0; 
/*      */         break;
/*      */       case 5:
/* 1856 */         this.gGameScore += 500;
/*      */         return;
/*      */       case 6:
/* 1859 */         this.gGameScore += 999;
/*      */         return;
/*      */       case 7:
/* 1862 */         if (this.gPlayer.power < 5)
/* 1863 */           this.gPlayer.power = (byte)(this.gPlayer.power + 1); 
/*      */         break;
/*      */       case 8:
/* 1866 */         this.gPlayer.power = 5;
/*      */         break;
/*      */       case 12:
/*      */       case 13:
/*      */       case 14:
/* 1871 */         if (this.gPlayer.life < 6)
/* 1872 */           this.gPlayer.life = (byte)(this.gPlayer.life + 1); 
/*      */         break;
/*      */       case 9:
/* 1875 */         if (this.gMissileType != 2) {
/* 1876 */           this.gMissileType = 2;
/* 1877 */           this.gCurrentMissileMax = 0;
/*      */         } 
/* 1879 */         if (this.gCurrentMissileMax + 2 <= 4)
/* 1880 */           this.gCurrentMissileMax = (byte)(this.gCurrentMissileMax + 2); 
/*      */         break;
/*      */       case 10:
/* 1883 */         if (this.gMissileType != 1) {
/* 1884 */           this.gMissileType = 1;
/* 1885 */           this.gCurrentMissileMax = 0;
/*      */         } 
/* 1887 */         if (this.gCurrentMissileMax + 2 <= 4)
/* 1888 */           this.gCurrentMissileMax = (byte)(this.gCurrentMissileMax + 2); 
/*      */         break;
/*      */       case 11:
/* 1891 */         for (j = 0; j < 100; j = (short)(j + 1)) {
/* 1892 */           if (this.gBullet[j][0] > 3) {
/*      */             
/* 1894 */             for (int ii = 0; ii < 6; ii++) {
/* 1895 */               this.gBullet[j][ii] = 0;
/*      */             }
/*      */             
/* 1898 */             this.gBulletCount = (byte)(this.gBulletCount - 1);
/*      */           } 
/*      */         }  break;
/*      */     } 
/* 1902 */     this.gGameScore += 
/* 1903 */       666;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void getBomb(byte type) {
/* 1918 */     if (this.gPlayer.bomb < 6) {
/* 1919 */       this.gBombType[this.gPlayer.bomb] = type;
/* 1920 */       this.gPlayer.bomb = (byte)(this.gPlayer.bomb + 1);
/*      */     } else {
/* 1922 */       this.gGameScore += 888;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private byte getAimIndex() {
/* 1939 */     byte bak = -1;
/* 1940 */     for (byte idx = 0; idx < 5; idx = (byte)(idx + 1)) {
/* 1941 */       if ((this.gEnemy[idx]).type != 0) {
/*      */         
/* 1943 */         bak = idx;
/* 1944 */         if (getRand(2) == 1)
/* 1945 */           return idx; 
/*      */       } 
/* 1947 */     }  return bak;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dealEnemyState() {
/* 1962 */     short type = 0;
/*      */ 
/*      */     
/* 1965 */     for (byte i = 0; i < 5; i = (byte)(i + 1)) {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1970 */       type = (this.gEnemy[i]).type;
/*      */ 
/*      */       
/* 1973 */       if (type == 0 || type > 200)
/*      */         continue; 
/* 1975 */       short x = (this.gEnemy[i]).x;
/* 1976 */       short y = (this.gEnemy[i]).y;
/* 1977 */       short wide = enemySize[(type - 1) * 2];
/* 1978 */       short high = enemySize[(type - 1) * 2 + 1];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1985 */       if ((this.gEnemy[i]).health <= 0) {
/*      */ 
/*      */         
/* 1988 */         short idx = mallocBlastPT();
/* 1989 */         if (idx >= 0) {
/* 1990 */           this.gExplode[idx][ex_type] = (this.gEnemy[i]).explode;
/* 1991 */           this.gExplode[idx][ex_x] = (short)(x + (wide >> 1) - (explodeSize[(this.gExplode[idx][ex_type] - 1) * 2] >> 1));
/* 1992 */           this.gExplode[idx][ex_y] = (short)(y + (high >> 1) - (explodeSize[(this.gExplode[idx][ex_type] - 1) * 2 + 1] >> 1));
/* 1993 */           this.gExplode[idx][ex_picid] = 0;
/*      */         } 
/* 1995 */         this.gGameScore += (this.gEnemy[i]).reward;
/* 1996 */         if (5 == this.gGameSecretNum) {
/* 1997 */           this.gGameScore += (this.gEnemy[i]).reward;
/*      */         }
/* 1999 */         createItems(i);
/* 2000 */         destroyEnemy(i);
/*      */         
/*      */         continue;
/*      */       } 
/*      */       
/* 2005 */       if ((this.gEnemy[i]).offset < 100) {
/*      */         
/* 2007 */         if ((this.gEnemy[i]).aliveTime == 0) {
/* 2008 */           y = (short)(y + (this.gEnemy[i]).speedY);
/*      */         }
/* 2010 */         else if (y < (this.gEnemy[i]).pauseDelay) {
/* 2011 */           y = (short)(y + (this.gEnemy[i]).speedY);
/* 2012 */         } else if ((this.gEnemy[i]).aliveTime > 0) {
/* 2013 */           (this.gEnemy[i]).aliveTime = (short)((this.gEnemy[i]).aliveTime - 1);
/*      */         } 
/* 2015 */         x = (short)(x + (this.gEnemy[i]).speedX);
/*      */         
/* 2017 */         if ((this.gEnemy[i]).offset > 0 && 
/* 2018 */           this.gScreenMove % (this.gEnemy[i]).offset == 0) {
/* 2019 */           (this.gEnemy[i]).speedX = (byte)-(this.gEnemy[i]).speedX;
/*      */         }
/*      */         
/* 2022 */         if (y < MainMenu.screenWidth / 3 && (type < 19 || type > 20) && ((
/* 2023 */           x < MainMenu.screenX - (wide >> 1) && (this.gEnemy[i]).speedX < 0) || (
/* 2024 */           x > MainMenu.screenWidth - (wide >> 1) && (this.gEnemy[i]).speedX > 0))) {
/* 2025 */           (this.gEnemy[i]).speedX = (byte)-(this.gEnemy[i]).speedX;
/*      */         }
/*      */         
/* 2028 */         if (x + (this.gEnemy[i]).speedX <= -wide || x + (this.gEnemy[i]).speedX >= MainMenu.screenWidth || 
/* 2029 */           y + (this.gEnemy[i]).speedY <= -high || y + (this.gEnemy[i]).speedY >= MainMenu.screenHeight) {
/*      */           
/* 2031 */           destroyEnemy(i);
/*      */           
/*      */           continue;
/*      */         } 
/*      */       } else {
/* 2036 */         short enemyOffset = (short)((this.gEnemy[i]).offset - 100);
/* 2037 */         x = (short)(x + (this.gEnemy[i]).speedX);
/* 2038 */         y = (short)(y + (this.gEnemy[i]).speedY);
/* 2039 */         if (enemyOffset != 0 && 
/* 2040 */           this.gScreenMove % enemyOffset == 0) {
/* 2041 */           (this.gEnemy[i]).speedY = (byte)-(this.gEnemy[i]).speedY;
/*      */         }
/* 2043 */         if (x + (this.gEnemy[i]).speedX <= -wide || x + (this.gEnemy[i]).speedX >= MainMenu.screenWidth || 
/* 2044 */           y + (this.gEnemy[i]).speedY <= -high || y + (this.gEnemy[i]).speedY >= MainMenu.screenHeight) {
/*      */           
/* 2046 */           destroyEnemy(i);
/*      */           continue;
/*      */         } 
/*      */       } 
/* 2050 */       if ((this.gEnemy[i]).bulletType > 0) {
/* 2051 */         makeEnemyBullet(i);
/*      */       }
/*      */       
/* 2054 */       (this.gEnemy[i]).x = x;
/* 2055 */       (this.gEnemy[i]).y = y;
/* 2056 */       if ((this.gEnemy[i]).picId != enemyPic[type - 1] - 1) {
/*      */         
/* 2058 */         (this.gEnemy[i]).picId = (byte)((this.gEnemy[i]).picId + 1);
/* 2059 */         if ((this.gEnemy[i]).type < 45 && 
/* 2060 */           (this.gEnemy[i]).picId > enemyPic[type - 1] - 2)
/* 2061 */           (this.gEnemy[i]).picId = 0; 
/*      */       } 
/* 2063 */       if (this.gPlayerInit == 0 && 
/* 2064 */         checkIfHit(x, y, wide, high, this.gPlayer.x, this.gPlayer.y, playerSize[this.gSelectedPlayer * 2], 
/* 2065 */           playerSize[this.gSelectedPlayer * 2 + 1])) {
/*      */         
/* 2067 */         (this.gEnemy[i]).health = (short)((this.gEnemy[i]).health - 20);
/* 2068 */         this.gGameScore += 168;
/* 2069 */         if (6 != this.gGameSecretNum)
/*      */         {
/* 2071 */           if (!this.gIsBombing) {
/* 2072 */             this.gIsPlayerDestroyed = true;
/*      */           }
/*      */         }
/*      */       } 
/*      */       continue;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dealPlayerState() {
/* 2095 */     if (this.gScreenMove < 10 || this.gIsGameOver) {
/*      */       return;
/*      */     }
/* 2098 */     byte wide = playerSize[this.gSelectedPlayer * 2];
/* 2099 */     byte high = playerSize[this.gSelectedPlayer * 2 + 1];
/* 2100 */     if (this.gIsPlayerDestroyed) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2106 */       this.gIsPlayerDestroyed = false;
/* 2107 */       short idx = mallocBlastPT();
/* 2108 */       if (idx >= 0) {
/* 2109 */         this.gExplode[idx][ex_type] = 8;
/* 2110 */         this.gExplode[idx][ex_x] = (short)(this.gPlayer.x + (wide >> 1) - (explodeSize[14] >> 1));
/* 2111 */         this.gExplode[idx][ex_y] = (short)(this.gPlayer.y + (high >> 1) - (explodeSize[15] >> 1));
/* 2112 */         this.gExplode[idx][ex_picid] = 0;
/*      */       } 
/*      */       int jj;
/* 2115 */       for (jj = 0; jj < 100; jj++) {
/* 2116 */         for (int ii = 0; ii < 6; ii++) {
/* 2117 */           this.gBullet[jj][ii] = 0;
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 2122 */       for (jj = 0; jj < 4; jj++) {
/* 2123 */         for (int ii = 0; ii < 7; ii++) {
/* 2124 */           this.gMissile[jj][ii] = 0;
/*      */         }
/*      */       } 
/*      */       
/* 2128 */       this.gBulletCount = 0;
/* 2129 */       this.gMissileCount = 0;
/* 2130 */       this.gCurrentMissileMax = 0;
/* 2131 */       this.gMissileType = 0;
/* 2132 */       this.gPlayer.life = (byte)(this.gPlayer.life - 1);
/*      */       
/* 2134 */       if (this.gPlayer.life <= 0) {
/*      */ 
/*      */         
/* 2137 */         playSound(11);
/* 2138 */         this.gPlayer.x = 60;
/* 2139 */         this.gPlayer.y = 380;
/* 2140 */         this.gIsGameOver = true;
/* 2141 */         this.gTempDelay = 0;
/* 2142 */         if (this.gKey_State[4])
/* 2143 */           this.gKey_State[4] = false; 
/*      */       } else {
/* 2145 */         byte life = this.gPlayer.life;
/*      */ 
/*      */         
/* 2148 */         this.gPlayer.setValue((byte)playerData[this.gSelectedPlayer][0], playerData[this.gSelectedPlayer][1], 
/* 2149 */             playerData[this.gSelectedPlayer][2], (byte)playerData[this.gSelectedPlayer][3], 
/* 2150 */             (byte)playerData[this.gSelectedPlayer][4], (byte)playerData[this.gSelectedPlayer][5], 
/* 2151 */             (byte)playerData[this.gSelectedPlayer][6], (byte)playerData[this.gSelectedPlayer][7]);
/*      */         
/* 2153 */         this.gPlayer.life = life;
/* 2154 */         if (2 == this.gGameSecretNum) {
/* 2155 */           this.gPlayer.bomb = 6;
/*      */         }
/* 2157 */         for (int ii = 0; ii < 6; ii++) {
/* 2158 */           this.gBombType[ii] = this.gPlayer.type;
/*      */         }
/*      */         
/* 2161 */         this.gPlayerInit = 1;
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/* 2166 */     if ((this.gScreenMove & 0x1) == 0) {
/* 2167 */       this.gPlayer.picId = 0;
/*      */     } else {
/* 2169 */       this.gPlayer.picId = 1;
/* 2170 */     }  if ((this.gPlayerInit == 0 || this.gPlayerInit > 20) && !this.gIsMissionComplete) {
/*      */       
/* 2172 */       short playerspd = this.gPlayer.speed;
/* 2173 */       if (this.gKey_State[2]) {
/* 2174 */         if (this.gPlayer.x - playerspd > -(wide >> 1))
/* 2175 */           this.gPlayer.x = (short)(this.gPlayer.x - playerspd); 
/* 2176 */         this.gPlayer.picId = 2;
/*      */       }
/* 2178 */       else if (this.gKey_State[3]) {
/* 2179 */         if (this.gPlayer.x + playerspd < MainMenu.screenWidth - (wide >> 1))
/* 2180 */           this.gPlayer.x = (short)(this.gPlayer.x + playerspd); 
/* 2181 */         this.gPlayer.picId = 3;
/*      */       } 
/*      */       
/* 2184 */       if (this.gKey_State[1]) {
/* 2185 */         if (this.gPlayer.y - playerspd > -(high >> 1)) {
/* 2186 */           this.gPlayer.y = (short)(this.gPlayer.y - playerspd);
/*      */         }
/* 2188 */       } else if (this.gKey_State[0] && 
/* 2189 */         this.gPlayer.y + playerspd < MainMenu.screenHeight - (high >> 1)) {
/* 2190 */         this.gPlayer.y = (short)(this.gPlayer.y + playerspd);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2195 */       if (this.gKey_State[4] && 
/* 2196 */         this.gFireDelay > 1) {
/*      */         
/* 2198 */         this.gFireDelay = 0;
/* 2199 */         makePlayerBullet();
/*      */         
/* 2201 */         if ((this.gScreenMove & 0x11) < 2)
/* 2202 */           makeMissile(); 
/* 2203 */         this.gIsPlayerFire = true;
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 2208 */       this.gFireDelay = (byte)(this.gFireDelay + 1);
/* 2209 */       if (this.gKey_State[5] && !this.gIsBombing) {
/* 2210 */         makeBomb();
/*      */       }
/*      */     } 
/*      */     
/* 2214 */     this.gKey_State[5] = false;
/*      */     
/* 2216 */     if (this.gPlayerInit > 80) {
/* 2217 */       this.gPlayerInit = 0;
/* 2218 */     } else if (this.gPlayerInit != 0) {
/*      */       
/* 2220 */       this.gPlayerInit = (byte)(this.gPlayerInit + 1);
/* 2221 */       if (this.gPlayerInit < 25) {
/* 2222 */         this.gPlayer.y = (short)(this.gPlayer.y - 2);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dealBossState() {
/* 2240 */     if (this.gBossIndex >= 0) {
/* 2241 */       short x = (this.gEnemy[this.gBossIndex]).x;
/* 2242 */       short y = (this.gEnemy[this.gBossIndex]).y;
/* 2243 */       short wide = enemySize[(47 + this.gCorrespondMission - 2) * 2];
/* 2244 */       short high = enemySize[(47 + this.gCorrespondMission - 2) * 2 + 1];
/*      */       
/* 2246 */       if ((this.gEnemy[this.gBossIndex]).health <= 0) {
/*      */         
/* 2248 */         short idx = mallocBlastPT();
/* 2249 */         if (idx >= 0) {
/* 2250 */           this.gExplode[idx][ex_type] = (this.gEnemy[this.gBossIndex]).explode;
/* 2251 */           this.gExplode[idx][ex_x] = (short)(x + (wide >> 1) - (explodeSize[(this.gExplode[idx][ex_type] - 1) * 2] >> 1));
/* 2252 */           this.gExplode[idx][ex_y] = (short)(y + (high >> 1) - (explodeSize[(this.gExplode[idx][ex_type] - 1) * 2 + 1] >> 1));
/* 2253 */           this.gExplode[idx][ex_picid] = 0;
/*      */         } 
/* 2255 */         idx = mallocBlastPT();
/* 2256 */         if (idx >= 0) {
/* 2257 */           this.gExplode[idx][ex_type] = (short)(3 + getRand(6));
/* 2258 */           this.gExplode[idx][ex_x] = x;
/* 2259 */           this.gExplode[idx][ex_y] = y;
/* 2260 */           this.gExplode[idx][ex_picid] = 0;
/*      */         } 
/* 2262 */         idx = mallocBlastPT();
/* 2263 */         if (idx >= 0) {
/* 2264 */           this.gExplode[idx][ex_type] = (short)(3 + getRand(6));
/* 2265 */           this.gExplode[idx][ex_x] = x;
/* 2266 */           this.gExplode[idx][ex_y] = (short)(y + high - explodeSize[(this.gExplode[idx][ex_type] - 1) * 2 + 1]);
/* 2267 */           this.gExplode[idx][ex_picid] = 0;
/*      */         } 
/* 2269 */         idx = mallocBlastPT();
/* 2270 */         if (idx >= 0) {
/* 2271 */           this.gExplode[idx][ex_type] = (short)(3 + getRand(6));
/* 2272 */           this.gExplode[idx][ex_x] = (short)(x + wide - explodeSize[(this.gExplode[idx][ex_type] - 1) * 2]);
/* 2273 */           this.gExplode[idx][ex_y] = y;
/* 2274 */           this.gExplode[idx][ex_picid] = 0;
/*      */         } 
/* 2276 */         idx = mallocBlastPT();
/* 2277 */         if (idx >= 0) {
/* 2278 */           this.gExplode[idx][ex_type] = (short)(3 + getRand(6));
/* 2279 */           this.gExplode[idx][ex_x] = (short)(x + wide - explodeSize[(this.gExplode[idx][ex_type] - 1) * 2]);
/* 2280 */           this.gExplode[idx][ex_y] = (short)(y + high - explodeSize[(this.gExplode[idx][ex_type] - 1) * 2 + 1]);
/* 2281 */           this.gExplode[idx][ex_picid] = 0;
/*      */         } 
/* 2283 */         this.gGameScore += (this.gEnemy[this.gBossIndex]).reward;
/* 2284 */         if (5 == this.gGameSecretNum)
/* 2285 */           this.gGameScore += (this.gEnemy[this.gBossIndex]).reward; 
/* 2286 */         destroyEnemy(this.gBossIndex);
/* 2287 */         this.gBossIndex = -1;
/* 2288 */         this.gIsMissionComplete = true;
/* 2289 */         this.gTempDelay = 0;
/*      */         
/* 2291 */         for (short i = 0; i < 100; i = (short)(i + 1)) {
/*      */           
/* 2293 */           if (this.gBullet[i][0] > 3) {
/*      */             
/* 2295 */             for (int ii = 0; ii < 6; ii++) {
/* 2296 */               this.gBullet[i][ii] = 0;
/*      */             }
/*      */             
/* 2299 */             this.gBulletCount = (byte)(this.gBulletCount - 1);
/*      */           } 
/*      */         } 
/*      */         return;
/*      */       } 
/* 2304 */       dealBoss(wide, high);
/*      */       
/* 2306 */       makeBossBullet(this.gBossIndex);
/*      */ 
/*      */       
/* 2309 */       x = (this.gEnemy[this.gBossIndex]).x;
/* 2310 */       y = (this.gEnemy[this.gBossIndex]).y;
/* 2311 */       if ((this.gEnemy[this.gBossIndex]).picId != enemyPic[47 + this.gCorrespondMission - 2] - 1) {
/*      */         
/* 2313 */         (this.gEnemy[this.gBossIndex]).picId = (byte)((this.gEnemy[this.gBossIndex]).picId + 1);
/* 2314 */         if ((this.gEnemy[this.gBossIndex]).picId > enemyPic[47 + this.gCorrespondMission - 2] - 2)
/* 2315 */           (this.gEnemy[this.gBossIndex]).picId = 0; 
/*      */       } 
/* 2317 */       if (this.gPlayerInit == 0)
/*      */       {
/* 2319 */         if (checkIfHit(x, y, wide, high, this.gPlayer.x, this.gPlayer.y, playerSize[this.gSelectedPlayer * 2], 
/* 2320 */             playerSize[this.gSelectedPlayer * 2 + 1]))
/*      */         {
/* 2322 */           if (6 != this.gGameSecretNum)
/*      */           {
/* 2324 */             if (!this.gIsBombing) {
/* 2325 */               this.gIsPlayerDestroyed = true;
/*      */             }
/*      */           }
/*      */         }
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dealBoss(short wide, short high) {
/* 2347 */     short y = (short)((this.gEnemy[this.gBossIndex]).y + (high >> 1));
/*      */     
/* 2349 */     if (this.gBossInitDirect) {
/* 2350 */       if (y > -((this.gEnemy[this.gBossIndex]).speedY * 2)) {
/* 2351 */         short Direction = getRand(4);
/* 2352 */         if (Direction == 0) {
/* 2353 */           this.gBossMoveAction = 2;
/* 2354 */         } else if (Direction == 1) {
/* 2355 */           this.gBossMoveAction = 3;
/* 2356 */         }  if (Direction == 2) {
/* 2357 */           this.gBossMoveAction = 6;
/*      */         } else {
/* 2359 */           this.gBossMoveAction = 7;
/* 2360 */         }  this.gBossInitDirect = false;
/*      */       }
/*      */     
/* 2363 */     } else if (this.gBossMoveAction == 1 && (this.gEnemy[this.gBossIndex]).y > this.gBossMoveDownRange) {
/* 2364 */       short Direction = getRand(3);
/* 2365 */       if ((this.gEnemy[this.gBossIndex]).x + wide / 3 < MainMenu.screenX) {
/*      */         
/* 2367 */         if (Direction == 0)
/* 2368 */         { this.gBossMoveAction = 0; }
/* 2369 */         else if (Direction == 1)
/* 2370 */         { this.gBossMoveAction = 3; }
/*      */         else
/* 2372 */         { this.gBossMoveAction = 5; } 
/* 2373 */       } else if ((this.gEnemy[this.gBossIndex]).x + wide / 3 * 2 > MainMenu.screenWidth) {
/*      */         
/* 2375 */         if (Direction == 0)
/* 2376 */         { this.gBossMoveAction = 0; }
/* 2377 */         else if (Direction == 1)
/* 2378 */         { this.gBossMoveAction = 2; }
/*      */         else
/* 2380 */         { this.gBossMoveAction = 4; } 
/*      */       } 
/* 2382 */     } else if (this.gBossMoveAction == 0 && y < this.gBossMoveUpRange) {
/* 2383 */       short Direction = getRand(3);
/* 2384 */       if ((this.gEnemy[this.gBossIndex]).x + wide / 3 < MainMenu.screenX) {
/*      */         
/* 2386 */         if (Direction == 0)
/* 2387 */         { this.gBossMoveAction = 1; }
/* 2388 */         else if (Direction == 1)
/* 2389 */         { this.gBossMoveAction = 3; }
/*      */         else
/* 2391 */         { this.gBossMoveAction = 7; } 
/* 2392 */       } else if ((this.gEnemy[this.gBossIndex]).x + wide / 3 * 2 > MainMenu.screenWidth) {
/*      */         
/* 2394 */         if (Direction == 0)
/* 2395 */         { this.gBossMoveAction = 1; }
/* 2396 */         else if (Direction == 1)
/* 2397 */         { this.gBossMoveAction = 2; }
/*      */         else
/* 2399 */         { this.gBossMoveAction = 6; } 
/*      */       } 
/* 2401 */     } else if (this.gBossMoveAction == 2 && (this.gEnemy[this.gBossIndex]).x + wide / 3 < MainMenu.screenX) {
/* 2402 */       short Direction = getRand(3);
/* 2403 */       if ((this.gEnemy[this.gBossIndex]).y < this.gBossMoveUpRange) {
/*      */         
/* 2405 */         if (Direction == 0)
/* 2406 */         { this.gBossMoveAction = 1; }
/* 2407 */         else if (Direction == 1)
/* 2408 */         { this.gBossMoveAction = 3; }
/*      */         else
/* 2410 */         { this.gBossMoveAction = 7; } 
/* 2411 */       } else if (y > this.gBossMoveUpRange) {
/*      */         
/* 2413 */         if (Direction == 0)
/* 2414 */         { this.gBossMoveAction = 0; }
/* 2415 */         else if (Direction == 1)
/* 2416 */         { this.gBossMoveAction = 3; }
/*      */         else
/* 2418 */         { this.gBossMoveAction = 5; } 
/*      */       } 
/* 2420 */     } else if (this.gBossMoveAction == 3 && 
/* 2421 */       (this.gEnemy[this.gBossIndex]).x + wide / 3 * 2 > MainMenu.screenWidth) {
/* 2422 */       short Direction = getRand(3);
/* 2423 */       if ((this.gEnemy[this.gBossIndex]).y < this.gBossMoveUpRange) {
/*      */         
/* 2425 */         if (Direction == 0)
/* 2426 */         { this.gBossMoveAction = 1; }
/* 2427 */         else if (Direction == 1)
/* 2428 */         { this.gBossMoveAction = 2; }
/*      */         else
/* 2430 */         { this.gBossMoveAction = 6; } 
/* 2431 */       } else if (y > this.gBossMoveUpRange) {
/*      */         
/* 2433 */         if (Direction == 0)
/* 2434 */         { this.gBossMoveAction = 0; }
/* 2435 */         else if (Direction == 1)
/* 2436 */         { this.gBossMoveAction = 2; }
/*      */         else
/* 2438 */         { this.gBossMoveAction = 4; } 
/*      */       } 
/* 2440 */     } else if (this.gBossMoveAction == 4 && (
/* 2441 */       y < this.gBossMoveUpRange || (this.gEnemy[this.gBossIndex]).x + wide / 3 < MainMenu.screenX)) {
/* 2442 */       short Direction = getRand(2);
/* 2443 */       if (y < this.gBossMoveUpRange) {
/* 2444 */         if (Direction != 0) {
/* 2445 */           this.gBossMoveAction = 2;
/*      */         } else {
/* 2447 */           this.gBossMoveAction = 6;
/*      */         } 
/* 2449 */       } else if (Direction != 0) {
/* 2450 */         this.gBossMoveAction = 0;
/*      */       } else {
/* 2452 */         this.gBossMoveAction = 5;
/*      */       } 
/* 2454 */     } else if (this.gBossMoveAction == 6 && (
/* 2455 */       (this.gEnemy[this.gBossIndex]).y > this.gBossMoveDownRange || (this.gEnemy[this.gBossIndex]).x + wide / 3 < MainMenu.screenX)) {
/* 2456 */       short Direction = getRand(2);
/* 2457 */       if ((this.gEnemy[this.gBossIndex]).y > this.gBossMoveDownRange) {
/* 2458 */         if (Direction != 0) {
/* 2459 */           this.gBossMoveAction = 2;
/*      */         } else {
/* 2461 */           this.gBossMoveAction = 4;
/*      */         } 
/* 2463 */       } else if (Direction != 0) {
/* 2464 */         this.gBossMoveAction = 1;
/*      */       } else {
/* 2466 */         this.gBossMoveAction = 7;
/*      */       } 
/* 2468 */     } else if (this.gBossMoveAction == 5 && (
/* 2469 */       y < this.gBossMoveUpRange || (this.gEnemy[this.gBossIndex]).x + wide / 3 * 2 > MainMenu.screenWidth)) {
/* 2470 */       short Direction = getRand(2);
/* 2471 */       if (y < this.gBossMoveUpRange) {
/* 2472 */         if (Direction != 0) {
/* 2473 */           this.gBossMoveAction = 3;
/*      */         } else {
/* 2475 */           this.gBossMoveAction = 7;
/*      */         } 
/* 2477 */       } else if (Direction != 0) {
/* 2478 */         this.gBossMoveAction = 0;
/*      */       } else {
/* 2480 */         this.gBossMoveAction = 4;
/*      */       } 
/* 2482 */     } else if (this.gBossMoveAction == 7 && (
/* 2483 */       (this.gEnemy[this.gBossIndex]).y > this.gBossMoveDownRange || (this.gEnemy[this.gBossIndex]).x > MainMenu.screenWidth - 
/* 2484 */       wide / 3 * 2)) {
/* 2485 */       short Direction = getRand(2);
/* 2486 */       if ((this.gEnemy[this.gBossIndex]).y > this.gBossMoveDownRange) {
/* 2487 */         if (Direction != 0) {
/* 2488 */           this.gBossMoveAction = 3;
/*      */         } else {
/* 2490 */           this.gBossMoveAction = 5;
/*      */         } 
/* 2492 */       } else if (Direction != 0) {
/* 2493 */         this.gBossMoveAction = 1;
/*      */       } else {
/* 2495 */         this.gBossMoveAction = 6;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 2500 */     dealBossDirection(this.gBossMoveAction);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dealBossDirection(byte Direction) {
/* 2515 */     switch (Direction) {
/*      */       case 0:
/* 2517 */         (this.gEnemy[this.gBossIndex]).y = (short)((this.gEnemy[this.gBossIndex]).y - (this.gEnemy[this.gBossIndex]).speedY);
/*      */         break;
/*      */       case 1:
/* 2520 */         (this.gEnemy[this.gBossIndex]).y = (short)((this.gEnemy[this.gBossIndex]).y + (this.gEnemy[this.gBossIndex]).speedY);
/*      */         break;
/*      */       case 2:
/* 2523 */         (this.gEnemy[this.gBossIndex]).x = (short)((this.gEnemy[this.gBossIndex]).x - (this.gEnemy[this.gBossIndex]).speedX);
/*      */         break;
/*      */       case 3:
/* 2526 */         (this.gEnemy[this.gBossIndex]).x = (short)((this.gEnemy[this.gBossIndex]).x + (this.gEnemy[this.gBossIndex]).speedX);
/*      */         break;
/*      */       case 4:
/* 2529 */         (this.gEnemy[this.gBossIndex]).x = (short)((this.gEnemy[this.gBossIndex]).x - (this.gEnemy[this.gBossIndex]).speedX);
/* 2530 */         (this.gEnemy[this.gBossIndex]).y = (short)((this.gEnemy[this.gBossIndex]).y - (this.gEnemy[this.gBossIndex]).speedY);
/*      */         break;
/*      */       case 5:
/* 2533 */         (this.gEnemy[this.gBossIndex]).x = (short)((this.gEnemy[this.gBossIndex]).x + (this.gEnemy[this.gBossIndex]).speedX);
/* 2534 */         (this.gEnemy[this.gBossIndex]).y = (short)((this.gEnemy[this.gBossIndex]).y - (this.gEnemy[this.gBossIndex]).speedY);
/*      */         break;
/*      */       case 6:
/* 2537 */         (this.gEnemy[this.gBossIndex]).x = (short)((this.gEnemy[this.gBossIndex]).x - (this.gEnemy[this.gBossIndex]).speedX);
/* 2538 */         (this.gEnemy[this.gBossIndex]).y = (short)((this.gEnemy[this.gBossIndex]).y + (this.gEnemy[this.gBossIndex]).speedY);
/*      */         break;
/*      */       case 7:
/* 2541 */         (this.gEnemy[this.gBossIndex]).x = (short)((this.gEnemy[this.gBossIndex]).x + (this.gEnemy[this.gBossIndex]).speedX);
/* 2542 */         (this.gEnemy[this.gBossIndex]).y = (short)((this.gEnemy[this.gBossIndex]).y + (this.gEnemy[this.gBossIndex]).speedY);
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dealItems() {
/* 2563 */     for (short i = 0; i < 6; i = (short)(i + 1)) {
/* 2564 */       if (this.gItem[i][it_type] != 0) {
/*      */         short x;
/*      */         short y;
/* 2567 */         if ((this.gScreenMove & 0x1) != 0) {
/* 2568 */           x = (short)(this.gItem[i][it_x] + this.gItem[i][it_speedx]);
/* 2569 */           y = (short)(this.gItem[i][it_y] + this.gItem[i][it_speedy]);
/*      */         } else {
/* 2571 */           x = this.gItem[i][it_x];
/* 2572 */           y = this.gItem[i][it_y];
/*      */         } 
/*      */         
/* 2575 */         if (y + this.gItem[i][it_speedy] >= MainMenu.screenHeight) {
/* 2576 */           destroyItems(i);
/*      */         } else {
/*      */           
/* 2579 */           short goods_wide = itemSize[(this.gItem[i][it_type] - 1) * 2];
/* 2580 */           short goods_high = itemSize[(this.gItem[i][it_type] - 1) * 2 + 1];
/* 2581 */           if (x < MainMenu.screenX && this.gItem[i][it_speedx] < 0) {
/* 2582 */             this.gItem[i][it_speedx] = (short)-this.gItem[i][it_speedx];
/* 2583 */             x = MainMenu.screenX;
/* 2584 */           } else if (x > MainMenu.screenWidth - goods_wide && this.gItem[i][it_speedx] > 0) {
/* 2585 */             this.gItem[i][it_speedx] = (short)-this.gItem[i][it_speedx];
/* 2586 */             x = (short)(MainMenu.screenWidth - goods_wide);
/* 2587 */           } else if (this.gScreenMove % 60 == 0) {
/* 2588 */             this.gItem[i][it_speedx] = (short)-this.gItem[i][it_speedx];
/*      */           } 
/* 2590 */           short player_wide = playerSize[this.gSelectedPlayer * 2];
/* 2591 */           short player_high = playerSize[this.gSelectedPlayer * 2 + 1];
/*      */           
/* 2593 */           if (checkIfHit(x, y, goods_wide, goods_high, this.gPlayer.x, this.gPlayer.y, player_wide, player_high)) {
/* 2594 */             getItems(i);
/* 2595 */             destroyItems(i);
/*      */           } else {
/*      */             
/* 2598 */             this.gItem[i][it_x] = x;
/* 2599 */             this.gItem[i][it_y] = y;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dealBullet() {
/*      */     byte i;
/* 2623 */     for (i = 0; i < 100; i = (byte)(i + 1)) {
/*      */       
/* 2625 */       byte type = (byte)this.gBullet[i][0];
/* 2626 */       if (type != 0) {
/*      */ 
/*      */         
/* 2629 */         this.gBullet[i][2] = (short)(this.gBullet[i][2] + this.gBullet[i][4]);
/* 2630 */         this.gBullet[i][3] = (short)(this.gBullet[i][3] + this.gBullet[i][5]);
/*      */         
/* 2632 */         short wide = bulletSize[(type - 1) * 2];
/* 2633 */         short high = bulletSize[(type - 1) * 2 + 1];
/*      */ 
/*      */         
/* 2636 */         if (this.gBullet[i][2] + this.gBullet[i][4] <= -wide || 
/* 2637 */           this.gBullet[i][2] + this.gBullet[i][4] >= MainMenu.screenWidth || 
/* 2638 */           this.gBullet[i][3] + this.gBullet[i][5] <= -high || 
/* 2639 */           this.gBullet[i][3] + this.gBullet[i][5] >= MainMenu.screenHeight) {
/* 2640 */           destroyBullet(i);
/*      */ 
/*      */         
/*      */         }
/* 2644 */         else if (type <= 3) {
/*      */           
/* 2646 */           for (byte j = 0; j < 5 && 
/* 2647 */             !checkHitEnemy(wide, high, i, j); j = (byte)(j + 1));
/*      */         
/*      */         }
/*      */         else {
/*      */ 
/*      */           
/* 2653 */           checkHitPlayer(wide, high, i);
/*      */           
/* 2655 */           if ((this.gScreenMove & 0x1) != 0)
/* 2656 */             this.gBullet[i][1] = (short)(this.gBullet[i][1] + 1); 
/* 2657 */           if (this.gBullet[i][1] >= bulletPic[type - 1])
/* 2658 */             this.gBullet[i][1] = 0; 
/*      */         } 
/*      */       } 
/* 2661 */     }  if (this.gCurrentMissileMax > 0)
/*      */     {
/* 2663 */       for (i = 0; i < 4; i = (byte)(i + 1)) {
/* 2664 */         if (this.gMissile[i][0] != 0) {
/*      */           byte b1, b2;
/*      */           short tmptype;
/* 2667 */           byte xspd = (byte)this.gMissile[i][4];
/* 2668 */           byte yspd = (byte)this.gMissile[i][5];
/* 2669 */           short x = this.gMissile[i][2];
/* 2670 */           short y = this.gMissile[i][3];
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2675 */           short tmpidx = this.gMissile[i][1];
/*      */           
/* 2677 */           if (tmpidx == -1) {
/* 2678 */             tmptype = 0;
/*      */           } else {
/* 2680 */             tmptype = (this.gEnemy[tmpidx]).type;
/* 2681 */           }  if (tmpidx < 5 && tmptype == 0)
/*      */           {
/* 2683 */             this.gMissile[i][1] = -1;
/*      */           }
/*      */ 
/*      */ 
/*      */           
/* 2688 */           if (tmptype == 0) {
/* 2689 */             b1 = 0;
/* 2690 */             b2 = 0;
/*      */           } else {
/* 2692 */             if (tmptype > 200) {
/* 2693 */               b1 = enemySize[(47 + this.gCorrespondMission - 2) * 2];
/* 2694 */               b2 = enemySize[(47 + this.gCorrespondMission - 2) * 2 + 1];
/*      */             } else {
/* 2696 */               tmptype = (short)(tmptype - 1);
/* 2697 */               b1 = enemySize[tmptype * 2];
/* 2698 */               b2 = enemySize[tmptype * 2 + 1];
/*      */             } 
/* 2700 */             short ex = (short)((this.gEnemy[tmpidx]).x + (b1 >> 1));
/* 2701 */             short ey = (short)((this.gEnemy[tmpidx]).y + (b2 >> 1));
/* 2702 */             if (this.gMissile[i][1] >= 0) {
/* 2703 */               byte temp = followArith(ex, ey, this.gMissile[i][2], this.gMissile[i][3], xspd, yspd);
/* 2704 */               xspd = bulletSpeedMissile[temp * 2];
/* 2705 */               yspd = bulletSpeedMissile[temp * 2 + 1];
/*      */             } 
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2714 */           if (this.gMissile[i][0] == 1 && (this.gScreenMove & 0x1) != 0)
/* 2715 */             yspd = (byte)(yspd - 2); 
/* 2716 */           if (this.gMissile[i][0] == 2) {
/* 2717 */             b1 = 8;
/* 2718 */             b2 = 8;
/*      */           } else {
/* 2720 */             b1 = 6;
/* 2721 */             b2 = 28;
/*      */           } 
/* 2723 */           this.gMissile[i][2] = (short)(this.gMissile[i][2] + xspd);
/* 2724 */           this.gMissile[i][3] = (short)(this.gMissile[i][3] + yspd);
/* 2725 */           this.gMissile[i][4] = xspd;
/* 2726 */           this.gMissile[i][5] = yspd;
/*      */           
/* 2728 */           if (this.gMissile[i][2] + xspd <= -b1 || this.gMissile[i][2] + xspd >= MainMenu.screenWidth || 
/* 2729 */             this.gMissile[i][3] + yspd <= -b2 || this.gMissile[i][3] + yspd >= MainMenu.screenHeight) {
/* 2730 */             destroyMissile(i);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           }
/* 2738 */           else if (missileHitEnemy(i)) {
/* 2739 */             short idx = this.tmpIdx;
/* 2740 */             if ((this.gEnemy[idx]).type > 200) {
/* 2741 */               (this.gEnemy[idx]).picId = (byte)(enemyPic[47 + this.gCorrespondMission - 2] - 1);
/*      */             } else {
/* 2743 */               (this.gEnemy[idx]).picId = (byte)(enemyPic[(this.gEnemy[idx]).type - 1] - 1);
/* 2744 */             }  (this.gEnemy[idx]).health = (short)((this.gEnemy[idx]).health - this.gMissile[i][6]);
/* 2745 */             this.gGameScore += 28;
/* 2746 */             idx = mallocBlastPT();
/* 2747 */             if (idx >= 0) {
/* 2748 */               this.gExplode[idx][ex_type] = (short)(1 + getRand(2));
/* 2749 */               this.gExplode[idx][ex_x] = x;
/* 2750 */               this.gExplode[idx][ex_y] = (short)(y - 8);
/* 2751 */               this.gExplode[idx][ex_picid] = 0;
/*      */             } 
/* 2753 */             destroyMissile(i);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dealBomb() {
/* 2773 */     short x = 0, y = 0, wide = 0, high = 0;
/*      */     
/* 2775 */     if (this.gIsBombing) {
/* 2776 */       short type = this.gBomb[bo_type];
/*      */       
/* 2778 */       if (type == 1) {
/*      */         
/* 2780 */         this.gBomb[bo_x] = (short)(this.gPlayer.x + (playerSize[this.gSelectedPlayer * 2] >> 1));
/* 2781 */         this.gBomb[bo_y] = (short)(this.gPlayer.y + (playerSize[this.gSelectedPlayer * 2 + 1] >> 1));
/* 2782 */         wide = bombSize[(type - 1) * 2];
/* 2783 */         high = bombSize[(type - 1) * 2 + 1];
/* 2784 */         if (this.gBomb[bo_picid] < 3) {
/* 2785 */           x = (short)(this.gBomb[bo_x] - (wide >> 1));
/* 2786 */           y = (short)(this.gBomb[bo_y] - (high >> 1));
/*      */         } else {
/* 2788 */           x = (short)(this.gBomb[bo_x] - (wide >> 1));
/* 2789 */           y = 0;
/* 2790 */           high = (short)(this.gBomb[bo_y] + 35 + this.gBomb[bo_y] / 6);
/*      */         } 
/* 2792 */       } else if (type == 2) {
/*      */         
/* 2794 */         this.gBomb[bo_y] = (short)(this.gBomb[bo_y] - 10 - this.gBombDelay * 2);
/* 2795 */         wide = (short)(bombSize[(type - 1) * 2] + 46);
/* 2796 */         high = (short)(bombSize[(type - 1) * 2 + 1] + 6);
/* 2797 */         x = this.gBomb[bo_x];
/* 2798 */         y = this.gBomb[bo_y];
/* 2799 */       } else if (type == 3) {
/*      */         
/* 2801 */         if (this.gBomb[bo_picid] < 2) {
/* 2802 */           this.gBomb[bo_x] = (short)(this.gPlayer.x + (playerSize[this.gSelectedPlayer * 2] >> 1));
/* 2803 */           this.gBomb[bo_y] = (short)(this.gPlayer.y + (playerSize[this.gSelectedPlayer * 2 + 1] >> 1));
/* 2804 */           wide = (short)(bombSize[(type - 1) * 2] + 10);
/* 2805 */           high = (short)(bombSize[(type - 1) * 2 + 1] + 16);
/* 2806 */           x = (short)(this.gBomb[bo_x] - (wide >> 1));
/* 2807 */           y = (short)(this.gBomb[bo_y] - (high >> 1));
/* 2808 */         } else if (this.gBomb[bo_picid] == 2) {
/* 2809 */           wide = 4;
/* 2810 */           high = 380;
/* 2811 */           this.gBomb[bo_x] = (short)(this.gPlayer.x + (playerSize[this.gSelectedPlayer * 2] >> 1));
/* 2812 */           x = (short)(this.gBomb[bo_x] - (wide >> 1));
/* 2813 */           y = 0;
/*      */         } else {
/* 2815 */           wide = 38;
/* 2816 */           high = 380;
/* 2817 */           x = (short)(this.gBomb[bo_x] - 30 - this.gBombDelay * 8);
/* 2818 */           y = 0;
/* 2819 */           destroyAllBullet(x, y, wide, high);
/* 2820 */           destroyAllEnemy(x, y, wide, high);
/* 2821 */           x = (short)(this.gBomb[bo_x] - 10 + this.gBombDelay * 8);
/* 2822 */           y = 0;
/*      */         } 
/* 2824 */       } else if (type == 4) {
/*      */         
/* 2826 */         wide = bombSize[(type - 1) * 2];
/* 2827 */         high = bombSize[(type - 1) * 2 + 1];
/* 2828 */         this.gBomb[bo_x] = (short)(this.gPlayer.x + (playerSize[this.gSelectedPlayer * 2] >> 1));
/* 2829 */         this.gBomb[bo_y] = (short)(this.gPlayer.y + (playerSize[this.gSelectedPlayer * 2 + 1] >> 1));
/* 2830 */         x = (short)(this.gBomb[bo_x] - (wide >> 1));
/* 2831 */         y = (short)(this.gBomb[bo_y] - (high >> 1));
/*      */       } 
/*      */       
/* 2834 */       destroyAllBullet(x, y, wide, high);
/* 2835 */       destroyAllEnemy(x, y, wide, high);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void destroyAllBullet(short x, short y, short wide, short high) {
/* 2853 */     for (short i = 0; i < 100; i = (short)(i + 1)) {
/* 2854 */       if (this.gBullet[i][0] > 3)
/*      */       {
/* 2856 */         if (checkIfHit(this.gBullet[i][2], this.gBullet[i][3], bulletSize[(this.gBullet[i][0] - 1) * 2], 
/* 2857 */             bulletSize[(this.gBullet[i][0] - 1) * 2 + 1], x, y, wide, high)) {
/* 2858 */           destroyBullet(i);
/*      */         }
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void destroyAllEnemy(short x, short y, short wide, short high) {
/* 2877 */     for (short i = 0; i < 5; i = (short)(i + 1)) {
/* 2878 */       if ((this.gEnemy[i]).type != 0) {
/*      */         short enemywide; short enemyhigh;
/* 2880 */         if ((this.gEnemy[i]).type > 200) {
/* 2881 */           enemywide = enemySize[(47 + this.gCorrespondMission - 2) * 2];
/* 2882 */           enemyhigh = enemySize[(47 + this.gCorrespondMission - 2) * 2 + 1];
/*      */         } else {
/* 2884 */           enemywide = enemySize[((this.gEnemy[i]).type - 1) * 2];
/* 2885 */           enemyhigh = enemySize[((this.gEnemy[i]).type - 1) * 2 + 1];
/*      */         } 
/* 2887 */         if (checkIfHit((this.gEnemy[i]).x, (this.gEnemy[i]).y, enemywide, enemyhigh, x, y, wide, high)) {
/* 2888 */           (this.gEnemy[i]).health = (short)((this.gEnemy[i]).health - this.gBomb[bo_power]);
/* 2889 */           this.gGameScore += 88;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean checkHitEnemy(short bulletWide, short bulletHigh, byte i, byte j) {
/* 2910 */     short enemy_wide, enemy_high, type = (this.gEnemy[j]).type;
/* 2911 */     if (type == 0) {
/* 2912 */       return false;
/*      */     }
/* 2914 */     short bullet_x = this.gBullet[i][2];
/* 2915 */     short bullet_y = this.gBullet[i][3];
/* 2916 */     short enemy_x = (this.gEnemy[j]).x;
/* 2917 */     short enemy_y = (this.gEnemy[j]).y;
/*      */     
/* 2919 */     if (type > 200) {
/*      */       
/* 2921 */       enemy_wide = enemySize[(47 + this.gCorrespondMission - 2) * 2];
/* 2922 */       enemy_high = enemySize[(47 + this.gCorrespondMission - 2) * 2 + 1];
/*      */     } else {
/* 2924 */       enemy_wide = enemySize[(type - 1) * 2];
/* 2925 */       enemy_high = enemySize[(type - 1) * 2 + 1];
/*      */     } 
/* 2927 */     if (checkIfHit(bullet_x, bullet_y, bulletWide, bulletHigh, enemy_x, enemy_y, enemy_wide, enemy_high)) {
/*      */       
/* 2929 */       if (type > 200) {
/* 2930 */         (this.gEnemy[j]).picId = (byte)(enemyPic[47 + this.gCorrespondMission - 2] - 1);
/*      */       } else {
/* 2932 */         (this.gEnemy[j]).picId = (byte)(enemyPic[(this.gEnemy[j]).type - 1] - 1);
/* 2933 */       }  short idx = mallocBlastPT();
/* 2934 */       if (idx >= 0) {
/* 2935 */         this.gExplode[idx][ex_type] = (short)(1 + getRand(2));
/* 2936 */         this.gExplode[idx][ex_x] = bullet_x;
/* 2937 */         this.gExplode[idx][ex_y] = (short)(bullet_y - 2);
/* 2938 */         this.gExplode[idx][ex_picid] = 0;
/*      */       } 
/* 2940 */       (this.gEnemy[j]).health = (short)((this.gEnemy[j]).health - playerBulletFloorPower[this.gSelectedPlayer][this.gPlayer.power - 1] - 1);
/* 2941 */       destroyBullet(i);
/* 2942 */       this.gGameScore += 28;
/* 2943 */       return true;
/*      */     } 
/* 2945 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean missileHitEnemy(short i) {
/* 2964 */     short x = this.gMissile[i][2];
/* 2965 */     short y = this.gMissile[i][3];
/* 2966 */     for (short eidx = 0; eidx < 5; eidx = (short)(eidx + 1)) {
/* 2967 */       short type = (this.gEnemy[eidx]).type;
/* 2968 */       if (type != 0) {
/*      */         short wide, high; byte bulletwide, bullethigh;
/* 2970 */         type = (short)(type - 1);
/* 2971 */         short ex = (this.gEnemy[eidx]).x;
/* 2972 */         short ey = (this.gEnemy[eidx]).y;
/* 2973 */         if ((this.gEnemy[eidx]).type > 200) {
/* 2974 */           wide = enemySize[(47 + this.gCorrespondMission - 2) * 2];
/* 2975 */           high = enemySize[(47 + this.gCorrespondMission - 2) * 2 + 1];
/*      */         } else {
/* 2977 */           wide = enemySize[type * 2];
/* 2978 */           high = enemySize[type * 2 + 1];
/*      */         } 
/* 2980 */         if (this.gMissile[i][0] == 2) {
/* 2981 */           bulletwide = 8;
/* 2982 */           bullethigh = 8;
/*      */         } else {
/* 2984 */           bulletwide = 6;
/* 2985 */           bullethigh = 28;
/*      */         } 
/* 2987 */         if (checkIfHit(x, y, bulletwide, bullethigh, ex, ey, wide, high)) {
/* 2988 */           this.tmpIdx = eidx;
/* 2989 */           return true;
/*      */         } 
/*      */       } 
/* 2992 */     }  return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void checkHitPlayer(short bullet_wide, short bullet_high, byte i) {
/* 3009 */     short player_x = (short)(this.gPlayer.x + 6);
/* 3010 */     short player_y = (short)(this.gPlayer.y + 7);
/* 3011 */     short player_wide = (short)(playerSize[this.gSelectedPlayer * 2] - 10);
/* 3012 */     short player_high = (short)(playerSize[this.gSelectedPlayer * 2 + 1] - 12);
/*      */     
/* 3014 */     if (checkIfHit(this.gBullet[i][2], this.gBullet[i][3], bullet_wide, bullet_high, player_x, player_y, player_wide, 
/* 3015 */         player_high)) {
/* 3016 */       if (6 != this.gGameSecretNum && 
/* 3017 */         this.gPlayerInit == 0 && !this.gIsBombing) {
/* 3018 */         this.gIsPlayerDestroyed = true;
/*      */       }
/* 3020 */       if (this.gBullet[i][0] != 21) {
/* 3021 */         destroyBullet(i);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean checkIfHit(short sx, short sy, short sw, short sh, short dx, short dy, short dw, short dh) {
/* 3038 */     short mw = 0, mh = 0;
/* 3039 */     sw = (short)(sw - sw / 6);
/* 3040 */     sh = (short)(sh - sh / 6);
/* 3041 */     dw = (short)(dw - dw / 6);
/* 3042 */     dh = (short)(dh - dh / 6);
/* 3043 */     if (dw > sw) {
/* 3044 */       dx = (short)(dx + dw / 10);
/*      */     } else {
/* 3046 */       sx = (short)(sx + sw / 10);
/* 3047 */     }  short cx = (short)(sx - dx);
/* 3048 */     short cy = (short)(sy - dy);
/* 3049 */     if (cx == 0 && cy == 0)
/* 3050 */       return true; 
/* 3051 */     if (cx >= 0 && cy >= 0) {
/* 3052 */       mw = dw;
/* 3053 */       mh = dh;
/* 3054 */     } else if (cx >= 0 && cy <= 0) {
/* 3055 */       mw = dw;
/* 3056 */       mh = sh;
/* 3057 */     } else if (cx <= 0 && cy >= 0) {
/* 3058 */       mw = sw;
/* 3059 */       mh = dh;
/* 3060 */     } else if (cx <= 0 && cy <= 0) {
/* 3061 */       mw = sw;
/* 3062 */       mh = sh;
/*      */     } 
/*      */     
/* 3065 */     if (Math.abs(cx) < mw && Math.abs(cy) < mh)
/* 3066 */       return true; 
/* 3067 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private short mallocEnemy() {
/* 3084 */     if (this.gEnemyCount >= 5)
/* 3085 */       return -1; 
/* 3086 */     for (short i = 0; i < 5; i = (short)(i + 1)) {
/* 3087 */       if ((this.gEnemy[i]).type == 0) {
/* 3088 */         this.gEnemyCount = (byte)(this.gEnemyCount + 1);
/* 3089 */         return i;
/*      */       } 
/*      */     } 
/* 3092 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private short mallocBullet() {
/* 3109 */     if (this.gBulletCount >= 100)
/* 3110 */       return -1; 
/* 3111 */     for (short i = 0; i < 100; i = (short)(i + 1)) {
/* 3112 */       if (this.gBullet[i][0] == 0) {
/* 3113 */         this.gBulletCount = (byte)(this.gBulletCount + 1);
/* 3114 */         return i;
/*      */       } 
/*      */     } 
/* 3117 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private byte mallocMissileBullet() {
/* 3134 */     if (this.gMissileCount >= this.gCurrentMissileMax)
/* 3135 */       return -1; 
/* 3136 */     for (byte i = 0; i < 4; i = (byte)(i + 1)) {
/* 3137 */       if (this.gMissile[i][0] == 0) {
/* 3138 */         this.gMissileCount = (byte)(this.gMissileCount + 1);
/* 3139 */         return i;
/*      */       } 
/*      */     } 
/* 3142 */     return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private short mallocItems() {
/* 3159 */     if (this.gItemCount >= 6)
/* 3160 */       return -1; 
/* 3161 */     for (short i = 0; i < 6; i = (short)(i + 1)) {
/* 3162 */       if (this.gItem[i][it_type] == 0) {
/* 3163 */         this.gItemCount = (byte)(this.gItemCount + 1);
/* 3164 */         return i;
/*      */       } 
/* 3166 */     }  return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private short mallocBlastPT() {
/* 3183 */     if (this.gExplodeCount >= 30)
/* 3184 */       return -1; 
/* 3185 */     for (short i = 0; i < 30; i = (short)(i + 1)) {
/* 3186 */       if (this.gExplode[i][ex_type] == 0) {
/* 3187 */         this.gExplodeCount = (byte)(this.gExplodeCount + 1);
/* 3188 */         return i;
/*      */       } 
/* 3190 */     }  return -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showBackScreen(Graphics g) {
/* 3210 */     this.gSrcRect.x = 0;
/* 3211 */     this.gSrcRect.w = MainMenu.screenWidth;
/* 3212 */     short Rect_y = (short)(this.gBackgroundHeight - MainMenu.screenHeight - this.gBackgroundOffset);
/*      */     
/* 3214 */     if (Rect_y < 0) {
/* 3215 */       this.gSrcRect.h = (short)(Rect_y + 320);
/* 3216 */       this.gSrcRect.y = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3221 */       gameDrawImage(ResInit.BackgroundImage[this.gCorrespondMission - 1], 0, -Rect_y, true, g);
/*      */       
/* 3223 */       this.gSrcRect.y = (short)(this.gBackgroundHeight + Rect_y);
/* 3224 */       this.gSrcRect.h = (short)-Rect_y;
/* 3225 */       gameDrawImage(ResInit.BackgroundImage[this.gCorrespondMission - 1], 0, 0, true, g);
/*      */     } else {
/* 3227 */       this.gSrcRect.h = MainMenu.screenHeight;
/* 3228 */       this.gSrcRect.y = Rect_y;
/* 3229 */       gameDrawImage(ResInit.BackgroundImage[this.gCorrespondMission - 1], 0, 0, true, g);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 3234 */     if (this.gIsBossAppear) {
/* 3235 */       this.gBackgroundOffset = (short)(this.gBackgroundOffset + 3);
/*      */     } else {
/* 3237 */       this.gBackgroundOffset = (short)(this.gBackgroundOffset + 2);
/* 3238 */     }  if (this.gBackgroundOffset >= this.gBackgroundHeight) {
/* 3239 */       this.gBackgroundOffset = 0;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showEnemy(Graphics g) {
/* 3262 */     for (short i = 0; i < 5; i = (short)(i + 1)) {
/* 3263 */       short type = (this.gEnemy[i]).type;
/* 3264 */       if (type != 0 && type <= 200) {
/*      */         
/* 3266 */         type = (short)(type - 1);
/*      */ 
/*      */         
/* 3269 */         short idx = (this.gEnemy[i]).picId;
/* 3270 */         if (idx == enemyPic[type] - 1) {
/* 3271 */           (this.gEnemy[i]).picId = 0;
/*      */         }
/* 3273 */         short x = (this.gEnemy[i]).x;
/* 3274 */         short y = (this.gEnemy[i]).y;
/*      */ 
/*      */         
/* 3277 */         short wide = enemySize[type * 2];
/* 3278 */         short high = enemySize[type * 2 + 1];
/* 3279 */         if (x > -wide && x < MainMenu.screenWidth && y > -high && y < MainMenu.screenHeight) {
/*      */           
/* 3281 */           setRect((short)(idx * wide), (short)0, wide, high);
/* 3282 */           if (type < 18) {
/* 3283 */             idx = (short)(type / 3); byte j;
/* 3284 */             for (j = 0; j < 15 && 
/* 3285 */               stageEnemy[this.gCorrespondMission - 1][j] != idx + 1; j = (byte)(j + 1));
/*      */ 
/*      */             
/* 3288 */             idx = (short)(type % 3);
/* 3289 */             j = (byte)(j * 3 + idx);
/*      */           }
/* 3291 */           else if (this.gMission <= 4) {
/* 3292 */             for (byte j = 0; j < 15; j = (byte)(j + 1)) {
/* 3293 */               if (stageEnemy[this.gCorrespondMission - 1][j] == type + 1) {
/* 3294 */                 if (this.gCorrespondMission < 4)
/* 3295 */                   j = (byte)(j + 6); 
/*      */                 break;
/*      */               } 
/*      */             } 
/*      */           } else {
/* 3300 */             byte j = (byte)(type - 18);
/*      */           } 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 3306 */           gameDrawImage(ResInit.enemyImage[(this.gEnemy[i]).type - 1][(this.gEnemy[i]).colors], x, y, true, g);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showBoss(Graphics g) {
/* 3331 */     if (this.gBossIndex >= 0) {
/* 3332 */       short idx = (this.gEnemy[this.gBossIndex]).picId;
/* 3333 */       if (idx == enemyPic[47 + this.gCorrespondMission - 2] - 1) {
/* 3334 */         (this.gEnemy[this.gBossIndex]).picId = 0;
/*      */       }
/* 3336 */       short x = (this.gEnemy[this.gBossIndex]).x;
/* 3337 */       short y = (this.gEnemy[this.gBossIndex]).y;
/*      */ 
/*      */       
/* 3340 */       short wide = enemySize[(47 + this.gCorrespondMission - 2) * 2];
/* 3341 */       short high = enemySize[(47 + this.gCorrespondMission - 2) * 2 + 1];
/* 3342 */       if (x <= -wide || x >= MainMenu.screenWidth || y <= -high || y >= MainMenu.screenHeight)
/*      */         return; 
/* 3344 */       setRect((short)(idx * wide), (short)0, wide, high);
/*      */ 
/*      */       
/* 3347 */       gameDrawImage(ResInit.enemyImage[47 + this.gCorrespondMission - 2][0], x, y, true, g);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showPlayer(Graphics g) {
/* 3369 */     if (this.gIsGameOver) {
/*      */       return;
/*      */     }
/* 3372 */     short x = this.gPlayer.x;
/* 3373 */     short y = this.gPlayer.y;
/*      */ 
/*      */     
/* 3376 */     byte wide = playerSize[this.gSelectedPlayer * 2];
/* 3377 */     byte high = playerSize[this.gSelectedPlayer * 2 + 1];
/* 3378 */     if (x <= -wide || x >= MainMenu.screenWidth || y <= -high || y >= MainMenu.screenHeight)
/*      */       return; 
/* 3380 */     if (this.gPlayerInit > 0 && (this.gScreenMove & 0x1) != 0)
/* 3381 */       this.gPlayer.picId = 5; 
/* 3382 */     setRect((short)(this.gPlayer.picId * wide), (short)0, wide, high);
/*      */ 
/*      */     
/* 3385 */     gameDrawImage(ResInit.playerImage[this.gSelectedPlayer], x, y, true, g);
/* 3386 */     if (this.gIsPlayerFire) {
/* 3387 */       this.gIsPlayerFire = false;
/* 3388 */       this.gSrcRect.x = (short)(4 * wide);
/*      */ 
/*      */       
/* 3391 */       gameDrawImage(ResInit.playerImage[this.gSelectedPlayer], x, y, true, g);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showBullet(Graphics g) {
/*      */     short i;
/* 3413 */     for (i = 0; i < 100; i = (short)(i + 1)) {
/* 3414 */       short type = this.gBullet[i][0];
/* 3415 */       if (type != 0) {
/*      */         
/* 3417 */         type = (short)(type - 1);
/* 3418 */         short x = this.gBullet[i][2];
/* 3419 */         short y = this.gBullet[i][3];
/*      */ 
/*      */ 
/*      */         
/* 3423 */         short wide = bulletSize[type * 2];
/* 3424 */         short high = bulletSize[type * 2 + 1];
/*      */         
/* 3426 */         if (x > -wide && x < MainMenu.screenWidth && y > -high && y < MainMenu.screenHeight)
/*      */         {
/*      */           
/* 3429 */           if (this.gBullet[i][0] < 21) {
/*      */             
/* 3431 */             short num = 0;
/* 3432 */             for (short j = 0; j < type; j = (short)(j + 1)) {
/* 3433 */               num = (short)(num + bulletPic[j]);
/*      */             }
/* 3435 */             gameDrawImage(ResInit.bulletImage[num + this.gBullet[i][1]], x, y, g);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           }
/*      */           else {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 3464 */             setRect((short)(this.gBullet[i][1] * wide), (short)0, wide, high);
/* 3465 */             destroyBullet(i);
/*      */ 
/*      */             
/* 3468 */             gameDrawImage(ResInit.bulletImage[59], x, y, true, g);
/*      */           }  } 
/*      */       } 
/*      */     } 
/* 3472 */     if (this.gCurrentMissileMax > 0)
/*      */     {
/* 3474 */       for (i = 0; i < 4; i = (short)(i + 1)) {
/* 3475 */         if (this.gMissile[i][0] != 0) {
/*      */           
/* 3477 */           short x = this.gMissile[i][2];
/* 3478 */           short y = this.gMissile[i][3];
/*      */ 
/*      */           
/* 3481 */           if (this.gMissile[i][0] == 2) {
/*      */             
/* 3483 */             short xpic = getMissilePicIndex(i);
/* 3484 */             short wide = 8;
/* 3485 */             short high = 8;
/* 3486 */             if (x > -wide && x < MainMenu.screenWidth && y > -high && y < MainMenu.screenHeight) {
/*      */ 
/*      */               
/* 3489 */               setRect((short)(xpic * wide), (short)0, wide, high);
/*      */ 
/*      */               
/* 3492 */               gameDrawImage(ResInit.bulletImage[58], x, y, true, g);
/*      */             } 
/*      */           } else {
/* 3495 */             short wide = 6;
/* 3496 */             short high = 28;
/* 3497 */             if (x > -wide && x < MainMenu.screenWidth && y > -high && y < MainMenu.screenHeight) {
/*      */ 
/*      */               
/* 3500 */               setRect((short)((this.gScreenMove & 0x1) * wide), (short)0, wide, high);
/*      */ 
/*      */               
/* 3503 */               gameDrawImage(ResInit.bulletImage[57], x, y, true, g);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private byte getMissilePicIndex(short i) {
/* 3524 */     byte misBulletDirection = 0;
/* 3525 */     short xspd = this.gMissile[i][4];
/* 3526 */     short yspd = this.gMissile[i][5];
/* 3527 */     for (byte temp = 0; temp < 16; temp = (byte)(temp + 1)) {
/* 3528 */       if (xspd == bulletSpeedMissile[temp * 2] && yspd == bulletSpeedMissile[temp * 2 + 1]) {
/* 3529 */         misBulletDirection = temp;
/*      */         break;
/*      */       } 
/*      */     } 
/* 3533 */     return misBulletDirection;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showExplode(Graphics g) {
/* 3554 */     for (short i = 0; i < 30; i = (short)(i + 1)) {
/* 3555 */       short type = this.gExplode[i][ex_type];
/* 3556 */       if (type != 0) {
/*      */ 
/*      */         
/* 3559 */         if (type > 2) {
/* 3560 */           playSound(0);
/*      */         }
/* 3562 */         type = (short)(type - 1);
/*      */         
/* 3564 */         short x = this.gExplode[i][ex_x];
/* 3565 */         short y = this.gExplode[i][ex_y];
/*      */ 
/*      */         
/* 3568 */         short wide = explodeSize[type * 2];
/* 3569 */         short high = explodeSize[type * 2 + 1];
/* 3570 */         short idx = this.gExplode[i][ex_picid];
/* 3571 */         this.gExplode[i][ex_picid] = (short)(this.gExplode[i][ex_picid] + 1);
/* 3572 */         if (this.gExplode[i][ex_picid] >= explodePic[type])
/* 3573 */           destroyExplodePT(i); 
/* 3574 */         if (x > -wide && x < MainMenu.screenWidth && y > -high && y < MainMenu.screenHeight)
/*      */         {
/*      */           
/* 3577 */           if (type < 2) {
/*      */ 
/*      */             
/* 3580 */             gameDrawImage(ResInit.explodeImage[0], x, y, g);
/*      */             
/* 3582 */             if (type == 0) {
/* 3583 */               switch (idx) {
/*      */ 
/*      */                 
/*      */                 case 0:
/* 3587 */                   gameDrawImage(ResInit.explodeImage[0], x, y, g);
/*      */                   break;
/*      */ 
/*      */ 
/*      */                 
/*      */                 case 1:
/* 3593 */                   gameDrawImage(ResInit.explodeImage[1], x, y, g);
/*      */                   break;
/*      */ 
/*      */ 
/*      */                 
/*      */                 case 2:
/* 3599 */                   gameDrawImage(ResInit.explodeImage[2], x, y, g);
/*      */                   break;
/*      */ 
/*      */ 
/*      */                 
/*      */                 case 3:
/* 3605 */                   gameDrawImage(ResInit.explodeImage[3], x, y, g);
/*      */                   break;
/*      */               } 
/*      */             
/*      */             } else {
/* 3610 */               switch (idx) {
/*      */ 
/*      */                 
/*      */                 case 0:
/* 3614 */                   gameDrawImage(ResInit.explodeImage[4], x, y, g);
/*      */                   break;
/*      */ 
/*      */ 
/*      */                 
/*      */                 case 1:
/* 3620 */                   gameDrawImage(ResInit.explodeImage[5], x, y, g);
/*      */                   break;
/*      */ 
/*      */ 
/*      */                 
/*      */                 case 2:
/* 3626 */                   gameDrawImage(ResInit.explodeImage[6], x, y, g);
/*      */                   break;
/*      */ 
/*      */ 
/*      */                 
/*      */                 case 3:
/* 3632 */                   gameDrawImage(ResInit.explodeImage[7], x, y, g);
/*      */                   break;
/*      */               } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             } 
/*      */           } else {
/* 3644 */             setRect((short)(idx * wide), (short)0, wide, high);
/*      */             
/* 3646 */             gameDrawImage(ResInit.explodeImage[type + 8 - 2], x, y, true, g);
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showBomb(Graphics g) {
/* 3667 */     if (this.gIsBombing) {
/* 3668 */       byte idx = (byte)this.gBomb[bo_picid];
/* 3669 */       if ((this.gScreenMove & 0x1) != 0) {
/* 3670 */         this.gBomb[bo_picid] = (short)(this.gBomb[bo_picid] + 1);
/*      */       }
/* 3672 */       short type = (short)(this.gBomb[bo_type] - 1);
/* 3673 */       short wide = bombSize[type * 2];
/* 3674 */       short high = bombSize[type * 2 + 1];
/*      */ 
/*      */       
/* 3677 */       if (this.gBomb[bo_type] == 1) {
/*      */         
/* 3679 */         this.gBombDelay = (byte)(this.gBombDelay + 1);
/* 3680 */         if (this.gBombDelay > 50) {
/*      */           
/* 3682 */           this.gIsBombing = false;
/* 3683 */           this.gBombDelay = 0;
/*      */         } 
/*      */         
/* 3686 */         this.gBomb[bo_x] = (short)(this.gPlayer.x + (playerSize[this.gSelectedPlayer * 2] >> 1));
/* 3687 */         this.gBomb[bo_y] = (short)(this.gPlayer.y + (playerSize[this.gSelectedPlayer * 2 + 1] >> 1));
/* 3688 */         if (idx < 3) {
/* 3689 */           short x = (short)(this.gBomb[bo_x] - (wide >> 1));
/* 3690 */           short y = (short)(this.gBomb[bo_y] - (high >> 1));
/*      */ 
/*      */           
/* 3693 */           setRect((short)(wide * idx), (short)0, wide, high);
/*      */ 
/*      */           
/* 3696 */           gameDrawImage(ResInit.bombImage[0], x, y, true, g);
/*      */         } else {
/*      */           
/* 3699 */           short x = this.gBomb[bo_x];
/*      */ 
/*      */           
/* 3702 */           showBomb1(x, this.gBomb[bo_y], idx, g);
/* 3703 */           idx = (byte)(idx + 1);
/* 3704 */           if (idx >= 6)
/* 3705 */             this.gBomb[bo_picid] = 4; 
/*      */           return;
/*      */         } 
/*      */       } else {
/* 3709 */         if (this.gBomb[bo_type] == 2) {
/*      */           
/* 3711 */           short y = this.gBomb[bo_y];
/*      */           
/* 3713 */           showBomb2((short)0, y, idx, g);
/*      */           
/* 3715 */           if (y < -high + 20) {
/* 3716 */             this.gBomb[bo_y] = MainMenu.screenHeight;
/* 3717 */             this.gBombDelay = (byte)(this.gBombDelay + 1);
/* 3718 */             if (this.gBombDelay >= 1) {
/* 3719 */               this.gBombDelay = 0;
/* 3720 */               this.gIsBombing = false;
/*      */             } 
/*      */           } 
/* 3723 */           if (this.gBomb[bo_picid] >= bombPic[type])
/* 3724 */             this.gBomb[bo_picid] = 0;  return;
/*      */         } 
/* 3726 */         if (this.gBomb[bo_type] == 3) {
/*      */           
/* 3728 */           if (idx < 2) {
/* 3729 */             wide = 52;
/* 3730 */             high = 109;
/* 3731 */             short x = (short)(this.gBomb[bo_x] - (wide >> 1));
/* 3732 */             short y = (short)(this.gBomb[bo_y] - (high >> 1));
/*      */ 
/*      */             
/* 3735 */             setRect((short)(wide * idx), (short)0, wide, high);
/*      */ 
/*      */             
/* 3738 */             gameDrawImage(ResInit.bombImage[4], x, y, true, g);
/* 3739 */           } else if (idx == 2) {
/* 3740 */             short x = (short)(this.gBomb[bo_x] - 2);
/*      */ 
/*      */             
/* 3743 */             showBomb3(x, (short)0, (byte)2, g);
/*      */           } else {
/* 3745 */             short x = (short)(this.gBomb[bo_x] - 30 - this.gBombDelay * 8);
/* 3746 */             short y = 0;
/*      */ 
/*      */             
/* 3749 */             showBomb3(x, y, (byte)3, g);
/*      */             
/* 3751 */             x = (short)(this.gBomb[bo_x] - 10 + this.gBombDelay * 8);
/* 3752 */             y = 0;
/*      */ 
/*      */             
/* 3755 */             showBomb3(x, y, (byte)4, g);
/*      */           } 
/* 3757 */           idx = (byte)(idx + 1);
/* 3758 */           if (idx > 3) {
/* 3759 */             this.gBombDelay = (byte)(this.gBombDelay + 1);
/* 3760 */             this.gBomb[bo_picid] = 3;
/*      */           } 
/* 3762 */           if (this.gBombDelay > 30) {
/* 3763 */             this.gBombDelay = 0;
/* 3764 */             this.gIsBombing = false;
/*      */           }  return;
/*      */         } 
/* 3767 */         if (this.gBomb[bo_type] == 4) {
/*      */           
/* 3769 */           this.gBombDelay = (byte)(this.gBombDelay + 1);
/* 3770 */           if (this.gBombDelay > 120) {
/*      */             
/* 3772 */             this.gIsBombing = false;
/* 3773 */             this.gBombDelay = 0;
/* 3774 */             this.gOtherTypeBomb = 0;
/*      */           } else {
/* 3776 */             short x = (short)(this.gBomb[bo_x] - (wide >> 1));
/* 3777 */             short y = (short)(this.gBomb[bo_y] - (high >> 1));
/*      */ 
/*      */             
/* 3780 */             setRect((short)(wide * idx), (short)0, wide, high);
/*      */ 
/*      */             
/* 3783 */             gameDrawImage(ResInit.bombImage[7], x, y, true, g);
/* 3784 */             idx = (byte)(idx + 1);
/* 3785 */             if (idx >= 4)
/* 3786 */               this.gBomb[bo_picid] = 0; 
/*      */             return;
/*      */           } 
/*      */         } 
/*      */       } 
/* 3791 */       if (this.gBomb[bo_picid] >= bombPic[type]) {
/* 3792 */         this.gIsBombing = false;
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showBomb1(short x, short y, byte idx, Graphics g) {
/* 3814 */     short wide = 92;
/* 3815 */     short high = 56;
/* 3816 */     x = (short)(x - (wide >> 1));
/* 3817 */     y = (short)(y - 10);
/* 3818 */     setRect((short)(wide * (idx - 3)), (short)0, wide, high);
/*      */     
/* 3820 */     gameDrawImage(ResInit.bombImage[1], x, y, true, g);
/*      */     
/* 3822 */     wide = 92;
/* 3823 */     high = 32;
/* 3824 */     if (y <= 0)
/*      */       return; 
/* 3826 */     setRect((short)(wide * (idx - 3)), (short)0, wide, high);
/* 3827 */     for (short i = 0; i < 10; i = (short)(i + 1)) {
/* 3828 */       y = (short)(y - high);
/* 3829 */       if (y >= 0) {
/*      */         
/* 3831 */         gameDrawImage(ResInit.bombImage[2], x, y, true, g);
/*      */       } else {
/* 3833 */         this.gSrcRect.y = (short)-y;
/* 3834 */         this.gSrcRect.h = (short)(high + y);
/*      */         
/* 3836 */         gameDrawImage(ResInit.bombImage[2], x, 0, true, g);
/*      */         break;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showBomb2(short x, short y, byte idx, Graphics g) {
/* 3860 */     short wide = bombSize[2];
/* 3861 */     short high = bombSize[3];
/* 3862 */     setRect((short)(wide * idx), (short)0, wide, high);
/*      */     
/* 3864 */     gameDrawImage(ResInit.bombImage[3], x, y, true, g);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showBomb3(short x, short y, byte idx, Graphics g) {
/* 3884 */     if (idx == 2) {
/* 3885 */       short wide = 4;
/* 3886 */       short high = MainMenu.screenHeight;
/* 3887 */       setRect((short)0, (short)0, wide, high);
/*      */       
/* 3889 */       gameDrawImage(ResInit.bombImage[5], x, y, g);
/*      */     } else {
/* 3891 */       if (x < -32 || x > 232)
/*      */         return; 
/* 3893 */       short wide = 40;
/* 3894 */       short high = MainMenu.screenHeight;
/* 3895 */       setRect((short)(wide * (idx - 3)), (short)0, wide, high);
/*      */       
/* 3897 */       gameDrawImage(ResInit.bombImage[6], x, y, true, g);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showItems(Graphics g) {
/* 3916 */     for (short i = 0; i < 6; i = (short)(i + 1)) {
/* 3917 */       short type = this.gItem[i][it_type];
/* 3918 */       if (type != 0) {
/*      */         
/* 3920 */         type = (short)(type - 1);
/* 3921 */         short x = this.gItem[i][it_x];
/* 3922 */         short y = this.gItem[i][it_y];
/*      */ 
/*      */         
/* 3925 */         short wide = itemSize[type * 2];
/* 3926 */         short high = itemSize[type * 2 + 1];
/* 3927 */         if (x > -wide && x < MainMenu.screenWidth && y > -high && y < MainMenu.screenHeight) {
/*      */           
/* 3929 */           setRect((short)(wide * this.gItem[i][it_picid]), (short)0, wide, high);
/*      */ 
/*      */           
/* 3932 */           gameDrawImage(ResInit.itemImage[type], x, y, true, g);
/*      */           
/* 3934 */           this.gItem[i][it_picid] = (short)(this.gItem[i][it_picid] + 1);
/* 3935 */           if (this.gItem[i][it_picid] >= itemPic[type]) {
/* 3936 */             this.gItem[i][it_picid] = 0;
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void setRect(short x, short y, short w, short h) {
/* 3954 */     this.gSrcRect.x = x;
/* 3955 */     this.gSrcRect.y = y;
/* 3956 */     this.gSrcRect.w = w;
/* 3957 */     this.gSrcRect.h = h;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showActiveLife(Graphics g) {
/* 3977 */     for (short i = 0; i < this.gPlayer.life - 1; i = (short)(i + 1)) {
/* 3978 */       short x = (short)(6 + i * 10);
/*      */ 
/*      */       
/* 3981 */       gameDrawImage(ResInit.lifeIcon[this.gSelectedPlayer], x, 6, g);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showActiveBomb(Graphics g) {
/* 4001 */     if (this.gIsGameOver) {
/*      */       return;
/*      */     }
/* 4004 */     for (short i = 0; i < this.gPlayer.bomb; i = (short)(i + 1)) {
/* 4005 */       short x = (short)(6 + i * 10);
/*      */ 
/*      */       
/* 4008 */       gameDrawImage(ResInit.bombIcon[this.gBombType[i] - 1], x, 16, g);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   String int2string(int value) {
/* 4023 */     String str = String.valueOf(value);
/* 4024 */     int len = str.length();
/* 4025 */     if (len < 7)
/* 4026 */       for (int i = 0; i < 7 - len; i++) {
/* 4027 */         str = "0" + str;
/*      */       } 
/* 4029 */     return str;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showActiveScore(Graphics g) {
/* 4048 */     drawString((short)170, (short)10, int2string(this.gGameScore), (byte)1, g);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showMissionInfo(Graphics g) {
/* 4068 */     if (this.gScreenMove < 68 && 
/* 4069 */       this.gScreenMove >= 10)
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 4075 */       if (this.gScreenMove < 60) {
/* 4076 */         setRect((short)(this.gMission * 12), (short)0, (short)12, (short)15);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 4081 */         if (this.gMission == 5) {
/* 4082 */           gameDrawImage(ResInit.otherImage[10], 63, 132, g);
/*      */         } else {
/* 4084 */           gameDrawImage(ResInit.otherImage[9], 66, 132, g);
/* 4085 */           gameDrawImage(ResInit.numberImage[0], 162, 135, true, g);
/*      */         } 
/*      */       } else {
/* 4088 */         this.gIsEnableEnemy = true;
/*      */       } 
/*      */     }
/*      */     
/* 4092 */     if (this.gIsMissionComplete) {
/*      */       
/* 4094 */       this.gTempDelay = (short)(this.gTempDelay + 1);
/* 4095 */       if (this.gTempDelay > 20 && !this.gIsGameFinished) {
/*      */ 
/*      */         
/* 4098 */         if (this.gMission >= 5) {
/*      */           
/* 4100 */           gameDrawImage(ResInit.otherImage[5], 88, 130, g);
/*      */         } else {
/* 4102 */           gameDrawImage(ResInit.otherImage[9], 77, 130, g);
/*      */         } 
/*      */         
/* 4105 */         gameDrawImage(ResInit.otherImage[3], 60, 150, g);
/*      */       } 
/* 4107 */       if (this.gTempDelay > 80) {
/* 4108 */         if (this.gMission >= 5) {
/* 4109 */           gameDrawImage(ResInit.otherImage[0], 0, 0, g);
/* 4110 */           if (this.gTempDelay > 180) {
/* 4111 */             this.gIsGameFinished = true;
/*      */           }
/*      */           return;
/*      */         } 
/* 4115 */         this.gMission = (byte)(this.gMission + 1);
/* 4116 */         this.gScreenMove = 0;
/* 4117 */         this.gTempDelay = 0;
/* 4118 */         this.gIsMissionComplete = false;
/* 4119 */         stageInit();
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 4127 */     if (this.gIsGameOver) {
/*      */       
/* 4129 */       setRect((short)(108 - this.gTempDelay / 20 * 12), (short)0, (short)12, (short)15);
/* 4130 */       this.gTempDelay = (short)(this.gTempDelay + 1);
/*      */       
/* 4132 */       gameDrawImage(ResInit.otherImage[6], 50, 140, g);
/* 4133 */       if (this.gContinueNum > 0) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 4139 */         gameDrawImage(ResInit.otherImage[11], 50, 200, g);
/* 4140 */         gameDrawImage(ResInit.otherImage[4], 87, 160, g);
/* 4141 */         gameDrawImage(ResInit.numberImage[0], 114, 170, true, g);
/*      */       }
/* 4143 */       else if (this.gContinueNum == 0 && this.gTempDelay > 30) {
/* 4144 */         this.gContinueNum = -1;
/*      */       } 
/* 4146 */       if (this.gKey_State[4] && this.gContinueNum > 0)
/* 4147 */         this.gTempDelay = (short)((this.gTempDelay / 20 + 1) * 20); 
/* 4148 */       if (this.gKey_State[6] || this.gTempDelay > 196 || (this.gContinueNum <= 0 && this.gTempDelay > 100)) {
/* 4149 */         this.gIsGameFinished = true;
/* 4150 */         this.gKey_State[6] = false; return;
/*      */       } 
/* 4152 */       if (this.gKey_State[4] && this.gContinueNum > 0) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 4159 */         this.gGameScore = 0;
/* 4160 */         this.gPlayer.setValue((byte)playerData[this.gSelectedPlayer][0], playerData[this.gSelectedPlayer][1], 
/* 4161 */             playerData[this.gSelectedPlayer][2], (byte)playerData[this.gSelectedPlayer][3], 
/* 4162 */             (byte)playerData[this.gSelectedPlayer][4], (byte)playerData[this.gSelectedPlayer][5], 
/* 4163 */             (byte)playerData[this.gSelectedPlayer][6], (byte)playerData[this.gSelectedPlayer][7]);
/* 4164 */         this.gPlayer.life = 1;
/* 4165 */         if (2 == this.gGameSecretNum)
/* 4166 */           this.gPlayer.bomb = 6; 
/* 4167 */         if (3 == this.gGameSecretNum) {
/* 4168 */           this.gPlayer.life = 6;
/*      */         }
/* 4170 */         for (int ii = 0; ii < 6; ii++) {
/* 4171 */           this.gBombType[ii] = this.gPlayer.type;
/*      */         }
/*      */         
/* 4174 */         this.gPlayerInit = 1;
/* 4175 */         this.gTempDelay = 0;
/* 4176 */         this.gIsGameOver = false;
/* 4177 */         if (4 != this.gGameSecretNum) {
/* 4178 */           this.gContinueNum = (byte)(this.gContinueNum - 1);
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void destroyEnemy(short i) {
/* 4199 */     this.gEnemy[i].setValue((short)0);
/*      */     
/* 4201 */     this.gEnemyCount = (byte)(this.gEnemyCount - 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void destroyBullet(short i) {
/* 4217 */     for (int ii = 0; ii < 6; ii++) {
/* 4218 */       this.gBullet[i][ii] = 0;
/*      */     }
/*      */     
/* 4221 */     this.gBulletCount = (byte)(this.gBulletCount - 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void destroyMissile(short i) {
/* 4237 */     for (int ii = 0; ii < 7; ii++) {
/* 4238 */       this.gMissile[i][ii] = 0;
/*      */     }
/*      */     
/* 4241 */     this.gMissileCount = (byte)(this.gMissileCount - 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void destroyItems(short i) {
/* 4257 */     for (int ii = 0; ii < 6; ii++) {
/* 4258 */       this.gItem[i][ii] = 0;
/*      */     }
/*      */     
/* 4261 */     this.gItemCount = (byte)(this.gItemCount - 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void destroyExplodePT(short i) {
/* 4277 */     for (int ii = 0; ii < 4; ii++) {
/* 4278 */       this.gExplode[i][ii] = 0;
/*      */     }
/*      */     
/* 4281 */     this.gExplodeCount = (byte)(this.gExplodeCount - 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeBulletToPlayer(short i, short bulletNum, short x, short y, byte type) {
/*      */     byte direction;
/* 4300 */     if (x == 0 && y == 0) {
/* 4301 */       x = (short)((this.gEnemy[i]).x + (enemySize[((this.gEnemy[i]).type - 1) * 2] >> 1));
/* 4302 */       y = (short)((this.gEnemy[i]).y + enemySize[((this.gEnemy[i]).type - 1) * 2 + 1] - 5);
/* 4303 */       type = (this.gEnemy[i]).bulletType;
/*      */     } else {
/* 4305 */       x = (short)(x + (this.gEnemy[i]).x);
/* 4306 */       y = (short)(y + (this.gEnemy[i]).y);
/*      */     } 
/* 4308 */     short idx = mallocBullet();
/* 4309 */     if (idx < 0)
/*      */       return; 
/* 4311 */     makeEnemyBulletInit(idx, type, x, y, (byte)0, (byte)5);
/* 4312 */     bulletGoToPlayer(idx);
/* 4313 */     if (bulletNum <= 1) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/* 4318 */     if (this.gBullet[idx][4] > 0) {
/*      */       
/* 4320 */       if (this.gBullet[idx][5] > 0)
/* 4321 */       { direction = 1; }
/* 4322 */       else if (this.gBullet[idx][5] < 0)
/* 4323 */       { direction = 3; }
/*      */       else
/* 4325 */       { direction = 2; } 
/* 4326 */     } else if (this.gBullet[idx][4] < 0) {
/*      */       
/* 4328 */       if (this.gBullet[idx][5] > 0) {
/* 4329 */         direction = 7;
/* 4330 */       } else if (this.gBullet[idx][5] < 0) {
/* 4331 */         direction = 5;
/*      */       } else {
/* 4333 */         direction = 6;
/*      */       }
/*      */     
/* 4336 */     } else if (this.gBullet[idx][5] > 0) {
/* 4337 */       direction = 0;
/*      */     } else {
/* 4339 */       direction = 4;
/*      */     } 
/*      */     
/* 4342 */     if (bulletNum >= 2) {
/* 4343 */       this.gBullet[idx][4] = bulletSpeedToPlayer[direction * 6];
/* 4344 */       this.gBullet[idx][5] = bulletSpeedToPlayer[direction * 6 + 1];
/*      */       
/* 4346 */       idx = mallocBullet();
/* 4347 */       if (idx < 0)
/*      */         return; 
/* 4349 */       makeEnemyBulletInit(idx, type, x, y, (byte)0, (byte)0);
/* 4350 */       this.gBullet[idx][4] = bulletSpeedToPlayer[direction * 6 + 2];
/* 4351 */       this.gBullet[idx][5] = bulletSpeedToPlayer[direction * 6 + 3];
/*      */     } 
/* 4353 */     if (bulletNum >= 3) {
/* 4354 */       idx = mallocBullet();
/* 4355 */       if (idx < 0)
/*      */         return; 
/* 4357 */       makeEnemyBulletInit(idx, type, x, y, (byte)0, (byte)0);
/* 4358 */       if (direction == 0)
/* 4359 */         direction = 8; 
/* 4360 */       this.gBullet[idx][4] = bulletSpeedToPlayer[direction * 6 - 2];
/* 4361 */       this.gBullet[idx][5] = bulletSpeedToPlayer[direction * 6 - 1];
/*      */     } 
/* 4363 */     if (bulletNum >= 4) {
/* 4364 */       idx = mallocBullet();
/* 4365 */       if (idx < 0)
/*      */         return; 
/* 4367 */       makeEnemyBulletInit(idx, type, x, y, (byte)0, (byte)0);
/* 4368 */       if (direction == 8)
/* 4369 */         direction = 0; 
/* 4370 */       this.gBullet[idx][4] = bulletSpeedToPlayer[direction * 6 + 4];
/* 4371 */       this.gBullet[idx][5] = bulletSpeedToPlayer[direction * 6 + 5];
/*      */     } 
/* 4373 */     if (bulletNum >= 5) {
/* 4374 */       idx = mallocBullet();
/* 4375 */       if (idx < 0)
/*      */         return; 
/* 4377 */       makeEnemyBulletInit(idx, type, x, y, (byte)0, (byte)0);
/* 4378 */       if (direction == 0)
/* 4379 */         direction = 8; 
/* 4380 */       this.gBullet[idx][4] = bulletSpeedToPlayer[direction * 6 - 4];
/* 4381 */       this.gBullet[idx][5] = bulletSpeedToPlayer[direction * 6 - 3];
/*      */     } 
/* 4383 */     if (bulletNum >= 6) {
/* 4384 */       idx = mallocBullet();
/* 4385 */       if (idx < 0)
/*      */         return; 
/* 4387 */       makeEnemyBulletInit(idx, type, x, y, (byte)0, (byte)4);
/* 4388 */       bulletGoToPlayer(idx);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeBulletToFront(short i, short bulletNum, short x, short y, byte type) {
/* 4405 */     short idx = 0;
/*      */ 
/*      */     
/* 4408 */     if (x == 0 && y == 0) {
/* 4409 */       x = (short)((this.gEnemy[i]).x + (enemySize[((this.gEnemy[i]).type - 1) * 2] >> 1));
/* 4410 */       y = (short)((this.gEnemy[i]).y + enemySize[((this.gEnemy[i]).type - 1) * 2 + 1] - 5);
/* 4411 */       type = (this.gEnemy[i]).bulletType;
/*      */     } else {
/* 4413 */       x = (short)(x + (this.gEnemy[i]).x);
/* 4414 */       y = (short)(y + (this.gEnemy[i]).y);
/*      */     } 
/*      */     
/* 4417 */     short offSet = 0;
/* 4418 */     for (i = 0; i < bulletNum; i = (short)(i + 1)) {
/* 4419 */       offSet = (short)(offSet + i * 2);
/*      */     }
/* 4421 */     for (i = 0; i < bulletNum; i = (short)(i + 1)) {
/* 4422 */       offSet = (short)(offSet + 1); byte spx = enemyBulletToFront[offSet];
/* 4423 */       offSet = (short)(offSet + 1); byte spy = enemyBulletToFront[offSet];
/* 4424 */       idx = mallocBullet();
/* 4425 */       if (idx < 0)
/*      */         return; 
/* 4427 */       if (spx == 0 && spy == 0) {
/* 4428 */         makeEnemyBulletInit(idx, type, x, y, (byte)0, (byte)4);
/* 4429 */         bulletGoToPlayer(idx);
/*      */       } else {
/* 4431 */         makeEnemyBulletInit(idx, type, x, y, spx, spy);
/*      */       } 
/* 4433 */     }  if (bulletNum == 1 && getRand(2) == 1) {
/* 4434 */       bulletGoToPlayer(idx);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void makeEnemyBulletInit(short i, byte type, short x, short y, byte xspd, byte yspd) {
/* 4448 */     this.gBullet[i][0] = type;
/* 4449 */     this.gBullet[i][2] = x;
/* 4450 */     this.gBullet[i][3] = y;
/* 4451 */     this.gBullet[i][4] = xspd;
/* 4452 */     this.gBullet[i][5] = yspd;
/* 4453 */     this.gBullet[i][1] = getRand(bulletPic[this.gBullet[i][0] - 1]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void bulletGoToPlayer(short i) {
/* 4471 */     short x = (short)(this.gBullet[i][2] - this.gPlayer.x + (playerSize[this.gSelectedPlayer * 2] >> 1));
/* 4472 */     short y = (short)(this.gBullet[i][3] - this.gPlayer.y + (playerSize[this.gSelectedPlayer * 2 + 1] >> 1));
/*      */     
/* 4474 */     boolean flag_x = true;
/* 4475 */     boolean flag_y = true;
/* 4476 */     if (x < 0) {
/* 4477 */       x = (short)-x;
/* 4478 */       flag_x = false;
/*      */     } 
/* 4480 */     if (y < 0) {
/* 4481 */       y = (short)-y;
/* 4482 */       flag_y = false;
/*      */     } 
/* 4484 */     if (x > 10 || y > 10) {
/*      */       
/* 4486 */       if (x > y) {
/* 4487 */         this.gBullet[i][4] = this.gBullet[i][5];
/* 4488 */         short scale = (short)(x / this.gBullet[i][5]);
/* 4489 */         if (scale <= 0)
/* 4490 */           scale = 1; 
/* 4491 */         this.gBullet[i][5] = (short)(y / scale);
/*      */       } else {
/* 4493 */         short scale = (short)(y / this.gBullet[i][5]);
/* 4494 */         if (scale <= 0)
/* 4495 */           scale = 1; 
/* 4496 */         this.gBullet[i][4] = (short)(x / scale);
/*      */       } 
/* 4498 */       if (flag_x)
/* 4499 */         this.gBullet[i][4] = (short)-this.gBullet[i][4]; 
/* 4500 */       if (flag_y) {
/* 4501 */         this.gBullet[i][5] = (short)-this.gBullet[i][5];
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private byte followArith(short ex, short ey, short mx, short my, byte mxspd, byte myspd) {
/* 4519 */     byte misBulletDirection = 0;
/*      */     byte temp;
/* 4521 */     for (temp = 0; temp < 16; temp = (byte)(temp + 1)) {
/* 4522 */       if (mxspd == bulletSpeedMissile[temp * 2] && myspd == bulletSpeedMissile[temp * 2 + 1]) {
/* 4523 */         misBulletDirection = temp;
/*      */         break;
/*      */       } 
/*      */     } 
/* 4527 */     if (temp >= 16) {
/* 4528 */       misBulletDirection = 0;
/*      */     }
/* 4530 */     short sx = (short)(mx + bulletSpeedMissile[misBulletDirection * 2]);
/* 4531 */     short sy = (short)(my + bulletSpeedMissile[misBulletDirection * 2 + 1]);
/* 4532 */     sx = (short)Math.abs(sx - ex);
/* 4533 */     sy = (short)Math.abs(sy - ey);
/* 4534 */     int len = sx * sx + sy * sy;
/*      */     
/* 4536 */     if (misBulletDirection + 1 >= 16) {
/* 4537 */       temp = 0;
/*      */     } else {
/* 4539 */       temp = (byte)(misBulletDirection + 1);
/* 4540 */     }  sx = (short)(mx + bulletSpeedMissile[temp * 2]);
/* 4541 */     sy = (short)(my + bulletSpeedMissile[temp * 2 + 1]);
/* 4542 */     sx = (short)Math.abs(sx - ex);
/* 4543 */     sy = (short)Math.abs(sy - ey);
/* 4544 */     int len2 = sx * sx + sy * sy;
/*      */     
/* 4546 */     if (misBulletDirection - 1 < 0) {
/* 4547 */       temp = 15;
/*      */     } else {
/* 4549 */       temp = (byte)(misBulletDirection - 1);
/* 4550 */     }  sx = (short)(mx + bulletSpeedMissile[temp * 2]);
/* 4551 */     sy = (short)(my + bulletSpeedMissile[temp * 2 + 1]);
/* 4552 */     sx = (short)Math.abs(sx - ex);
/* 4553 */     sy = (short)Math.abs(sy - ey);
/* 4554 */     int len3 = sx * sx + sy * sy;
/*      */ 
/*      */     
/* 4557 */     temp = misBulletDirection;
/* 4558 */     if (len > len2) {
/* 4559 */       len = len2;
/* 4560 */       temp = (byte)(misBulletDirection + 1);
/* 4561 */       if (temp > 15)
/* 4562 */         temp = 0; 
/*      */     } 
/* 4564 */     if (len > len3) {
/* 4565 */       len = len3;
/* 4566 */       temp = (byte)(misBulletDirection - 1);
/* 4567 */       if (temp < 0)
/* 4568 */         temp = 15; 
/*      */     } 
/* 4570 */     return temp;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void showRanking(Graphics g) {
/* 4609 */     short y = 89;
/*      */     
/* 4611 */     int[] score = new int[2];
/*      */     
/*      */     byte i;
/* 4614 */     for (i = 0; i < 25 && 
/* 4615 */       this.gGameScore >= scoreLevel[i]; i = (byte)(i + 1));
/*      */ 
/*      */ 
/*      */     
/* 4619 */     byte level = (byte)(i + 1);
/* 4620 */     score[0] = level * 10 + this.gSelectedPlayer;
/* 4621 */     score[1] = this.gGameScore;
/* 4622 */     RMS.readScoreData();
/* 4623 */     if (!this.gIsSaved) {
/* 4624 */       RMS.saveScoreData(score);
/* 4625 */       this.gIsSaved = true;
/*      */     } 
/* 4627 */     RMS.closeRMS();
/*      */     
/* 4629 */     gameDrawImage(ResInit.rankingImage, 0, 0, g);
/* 4630 */     for (i = 0; i < 11; i = (byte)(i + 1)) {
/* 4631 */       level = (byte)(RMS.gSaveData[i][0] / 10);
/* 4632 */       byte name = (byte)(RMS.gSaveData[i][0] - level * 10);
/* 4633 */       int loadScore = RMS.gSaveData[i][1];
/* 4634 */       String str = int2string(loadScore);
/*      */ 
/*      */ 
/*      */       
/* 4638 */       if (i == 0 && level > 0) {
/*      */ 
/*      */         
/* 4641 */         gameDrawImage(ResInit.levelImage[level - 1], 148, 56, g);
/* 4642 */         drawString((short)130, (short)81, str, (byte)2, g);
/* 4643 */         gameDrawImage(ResInit.characterImage[name], 180, 56, g);
/* 4644 */       } else if (i == 0) {
/*      */ 
/*      */         
/* 4647 */         gameDrawImage(ResInit.otherImage[8], 154, 60, g);
/* 4648 */         gameDrawImage(ResInit.otherImage[8], 154, 81, g);
/*      */       } 
/*      */       
/* 4651 */       if (level > 0 && i > 0) {
/*      */ 
/*      */         
/* 4654 */         gameDrawImage(ResInit.levelImage[level - 1], 56, y + 1, g);
/* 4655 */         gameDrawImage(ResInit.characterImage[name], 88, y + 1, g);
/* 4656 */         if (i == RMS.lastScoreIndex - 1)
/* 4657 */         { drawString((short)140, (short)(y + 5), str, (byte)2, g); }
/*      */         else
/* 4659 */         { drawString((short)140, (short)(y + 5), str, (byte)1, g); } 
/* 4660 */       } else if (i > 0) {
/*      */ 
/*      */ 
/*      */         
/* 4664 */         gameDrawImage(ResInit.otherImage[7], 60, 95 + i * 18, g);
/* 4665 */         gameDrawImage(ResInit.otherImage[7], 92, 95 + i * 18, g);
/* 4666 */         gameDrawImage(ResInit.otherImage[7], 160, 95 + i * 18, g);
/*      */       } 
/*      */       
/* 4669 */       y = (short)(y + 18);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void drawString(short x1, short y1, String num, byte mode, Graphics g) {
/* 4686 */     int x = x1, y = y1;
/* 4687 */     byte i = 0;
/* 4688 */     this.gSrcRect.y = 0;
/* 4689 */     this.gSrcRect.w = 8;
/* 4690 */     this.gSrcRect.h = 7;
/* 4691 */     for (int j = 0; j < num.length(); j++) {
/* 4692 */       this.gSrcRect.x = (short)((num.charAt(j) - 48) * this.gSrcRect.w);
/* 4693 */       if (1 == mode) {
/*      */ 
/*      */         
/* 4696 */         gameDrawImage(ResInit.numberImage[1], x, y, true, g);
/* 4697 */       } else if (2 == mode) {
/*      */ 
/*      */         
/* 4700 */         gameDrawImage(ResInit.numberImage[2], x, y, true, g);
/* 4701 */       } else if (3 == mode) {
/* 4702 */         if (i != 0 || this.gSrcRect.x != 0)
/*      */         {
/*      */           
/* 4705 */           gameDrawImage(ResInit.numberImage[2], x, y, true, g); } 
/* 4706 */         i = (byte)(i + 1);
/*      */       } 
/* 4708 */       x += this.gSrcRect.w + 2;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void showGameOver(Graphics g) {
/* 4714 */     if (this.gIsGameFinished) {
/* 4715 */       this.isThreadAlive = false;
/*      */       
/* 4717 */       ResInit.loadRankingPic(false);
/* 4718 */       showRanking(g);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void closeGameCanvas() {
/* 4723 */     this.gIsLoadGame = true;
/* 4724 */     repaint();
/* 4725 */     serviceRepaints();
/* 4726 */     this.isThreadAlive = false;
/* 4727 */     this.thread = null;
/* 4728 */     this.random = null;
/* 4729 */     this.gPlayer = null;
/* 4730 */     for (int i = 0; i < 5; i++) {
/* 4731 */       this.gEnemy[i] = null;
/*      */     }
/*      */     
/* 4734 */     ResInit.gamePicInit(this.gSelectedPlayer, true);
/* 4735 */     ResInit.loadStagePic(this.gCorrespondMission, true);
/* 4736 */     loadSound(false);
/* 4737 */     if (RMS.gConfigData[1] == -1)
/* 4738 */       this.mainMenu.loadSound(true); 
/* 4739 */     System.gc();
/* 4740 */     ResInit.loadMenuPic(false);
/* 4741 */     MainMID.display.setCurrent((Displayable)this.mainMenu);
/* 4742 */     this.mainMenu = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void loadSound(boolean isLoad) {
/* 4747 */     if (!isLoad) {
/* 4748 */       if (this.gameSound != null) {
/* 4749 */         for (int i = 0; i < 13; i++) {
/* 4750 */           if (this.gameSound[i] != null && i != 8) {
/*      */             
/* 4752 */             if (this.gameSound[i].getState() == 400) {
/*      */               try {
/* 4754 */                 this.gameSound[i].stop();
/* 4755 */               } catch (MediaException e) {
/* 4756 */                 e.printStackTrace();
/*      */               } 
/*      */             }
/* 4759 */             this.gameSound[i].deallocate();
/* 4760 */             this.gameSound[i].close();
/* 4761 */             this.gameSound[i] = null;
/*      */           } 
/* 4763 */         }  this.gameSound = null;
/* 4764 */         System.gc();
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/* 4769 */     if (this.gameSound != null) {
/*      */       return;
/*      */     }
/*      */     
/* 4773 */     this.gameSound = new Player[13];
/*      */     try {
/* 4775 */       this.is = getClass().getResourceAsStream("/sound/1Explode1.wav");
/* 4776 */       this.gameSound[0] = Manager.createPlayer(this.is, "audio/x-wav");
/* 4777 */       this.gameSound[0].realize();
/* 4778 */       this.gameSound[1] = null;
/* 4779 */       this.gameSound[2] = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 4786 */       this.is = getClass().getResourceAsStream("/sound/4BossAppear.wav");
/* 4787 */       this.gameSound[3] = Manager.createPlayer(this.is, "audio/x-wav");
/* 4788 */       this.gameSound[3].realize();
/* 4789 */       this.is = getClass().getResourceAsStream("/sound/5ItemLife.wav");
/* 4790 */       this.gameSound[4] = Manager.createPlayer(this.is, "audio/x-wav");
/* 4791 */       this.gameSound[4].realize();
/* 4792 */       this.is = getClass().getResourceAsStream("/sound/6Shoot1.wav");
/* 4793 */       this.gameSound[5] = Manager.createPlayer(this.is, "audio/x-wav");
/* 4794 */       this.gameSound[5].realize();
/* 4795 */       this.is = getClass().getResourceAsStream("/sound/7Shoot2.wav");
/* 4796 */       this.gameSound[6] = Manager.createPlayer(this.is, "audio/x-wav");
/* 4797 */       this.gameSound[6].realize();
/* 4798 */       this.is = getClass().getResourceAsStream("/sound/8Shoot3.wav");
/* 4799 */       this.gameSound[7] = Manager.createPlayer(this.is, "audio/x-wav");
/* 4800 */       this.gameSound[7].realize();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 4806 */       this.is = getClass().getResourceAsStream("/sound/10Missile1.wav");
/* 4807 */       this.gameSound[9] = Manager.createPlayer(this.is, "audio/x-wav");
/* 4808 */       this.gameSound[9].realize();
/* 4809 */       this.is = getClass().getResourceAsStream("/sound/11Missile2.wav");
/* 4810 */       this.gameSound[10] = Manager.createPlayer(this.is, "audio/x-wav");
/* 4811 */       this.gameSound[10].realize();
/* 4812 */       this.is = getClass().getResourceAsStream("/sound/12GameOver.wav");
/* 4813 */       this.gameSound[11] = Manager.createPlayer(this.is, "audio/x-wav");
/* 4814 */       this.gameSound[11].realize();
/* 4815 */       this.is = getClass().getResourceAsStream("/sound/14StageMusic.wav");
/* 4816 */       this.gameSound[12] = Manager.createPlayer(this.is, "audio/x-wav");
/* 4817 */       this.gameSound[12].realize();
/* 4818 */       this.is = null;
/* 4819 */     } catch (IOException e) {
/* 4820 */       e.printStackTrace();
/* 4821 */     } catch (MediaException e) {
/* 4822 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void playSound(int i) {
/* 4829 */     if (this.gameSound == null || this.gameSound[i].getState() == 400) {
/*      */       return;
/*      */     }
/* 4832 */     if (i == 3) {
/* 4833 */       this.gameSound[i].setLoopCount(5);
/* 4834 */     } else if (i == 12) {
/* 4835 */       this.gameSound[i].setLoopCount(-1);
/*      */     } 
/*      */     
/*      */     try {
/* 4839 */       this.gameSound[i].prefetch();
/* 4840 */       this.gameSound[i].start();
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 4845 */     catch (MediaException e) {
/* 4846 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setVolume(int volume) {
/* 4853 */     this.vc = null;
/* 4854 */     for (int i = 0; i < 13; i++) {
/* 4855 */       if (this.gameSound[i] != null) {
/*      */         
/* 4857 */         this.vc = (VolumeControl)this.gameSound[i].getControl("VolumeControl");
/* 4858 */         this.vc.setLevel(volume);
/*      */       } 
/* 4860 */     }  this.vc = null;
/*      */   }
/*      */   
/*      */   private void gameDrawImage(Image image, int x, int y, Graphics g) {
/* 4864 */     g.drawImage(image, x, y, 20);
/*      */   }
/*      */   
/*      */   private void gameDrawImage(Image image, int x, int y, boolean b, Graphics g) {
/* 4868 */     g.drawRegion(image, this.gSrcRect.x, this.gSrcRect.y, this.gSrcRect.w, this.gSrcRect.h, 0, x, y, 20);
/*      */   }
/*      */ 
/*      */   
/*      */   private short getRand(int i) {
/* 4873 */     int r = this.random.nextInt();
/* 4874 */     r = (r >> 24) + (r >> 16) + (r >> 8) + r & 0xFF;
/* 4875 */     return (short)Math.abs(r % i);
/*      */   }
/*      */ }


/* Location:              D:\20-KEmulator\games\leitingzhanji-kongzhongbazhu.jar!\game\GameCanvas.class
 * Java compiler version: 1 (45.3)
 * JD-Core Version:       1.1.3
 */