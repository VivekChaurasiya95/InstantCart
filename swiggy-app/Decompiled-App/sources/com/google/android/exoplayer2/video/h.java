package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.l0;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends com.google.android.exoplayer2.mediacodec.n {
    public static final int[] V2 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean W2;
    public static boolean X2;
    public boolean A2;
    public boolean B2;
    public long C2;
    public long D2;
    public long E2;
    public int F2;
    public int G2;
    public int H2;
    public long I2;
    public long J2;
    public long K2;
    public int L2;
    public int M2;
    public int N2;
    public int O2;
    public float P2;
    public u Q2;
    public boolean R2;
    public int S2;
    public g T2;
    public l U2;
    public final Context m2;
    public final q n2;
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a o2;
    public final long p2;
    public final int q2;
    public final boolean r2;
    public com.google.android.exoplayer2.audio.d s2;
    public boolean t2;
    public boolean u2;
    public Surface v2;
    public DummySurface w2;
    public boolean x2;
    public int y2;
    public boolean z2;

    public h(Context context, com.google.android.exoplayer2.mediacodec.j jVar, boolean z, Handler handler, b0 b0Var) {
        super(2, jVar, z, 30.0f);
        this.p2 = 5000L;
        this.q2 = 50;
        Context applicationContext = context.getApplicationContext();
        this.m2 = applicationContext;
        this.n2 = new q(applicationContext);
        this.o2 = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(handler, b0Var, false, 8);
        this.r2 = "NVIDIA".equals(x.f19760c);
        this.D2 = -9223372036854775807L;
        this.M2 = -1;
        this.N2 = -1;
        this.P2 = -1.0f;
        this.y2 = 1;
        this.S2 = 0;
        this.Q2 = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0131  */
    /* JADX WARN: Code duplicated, block: B:104:0x013b  */
    /* JADX WARN: Code duplicated, block: B:105:0x013f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0149  */
    /* JADX WARN: Code duplicated, block: B:109:0x014d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0157  */
    /* JADX WARN: Code duplicated, block: B:113:0x015b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0165  */
    /* JADX WARN: Code duplicated, block: B:117:0x0169  */
    /* JADX WARN: Code duplicated, block: B:120:0x0173  */
    /* JADX WARN: Code duplicated, block: B:121:0x0177  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181  */
    /* JADX WARN: Code duplicated, block: B:125:0x0185  */
    /* JADX WARN: Code duplicated, block: B:128:0x018f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0193  */
    /* JADX WARN: Code duplicated, block: B:132:0x019d  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:137:0x01af  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:141:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:145:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:148:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:161:0x0203  */
    /* JADX WARN: Code duplicated, block: B:164:0x020d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0211  */
    /* JADX WARN: Code duplicated, block: B:168:0x021b  */
    /* JADX WARN: Code duplicated, block: B:169:0x021f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0229  */
    /* JADX WARN: Code duplicated, block: B:173:0x022d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0237  */
    /* JADX WARN: Code duplicated, block: B:177:0x023b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0245  */
    /* JADX WARN: Code duplicated, block: B:181:0x0249  */
    /* JADX WARN: Code duplicated, block: B:184:0x0253  */
    /* JADX WARN: Code duplicated, block: B:185:0x0257  */
    /* JADX WARN: Code duplicated, block: B:188:0x0261  */
    /* JADX WARN: Code duplicated, block: B:189:0x0265  */
    /* JADX WARN: Code duplicated, block: B:192:0x026f  */
    /* JADX WARN: Code duplicated, block: B:193:0x0273  */
    /* JADX WARN: Code duplicated, block: B:196:0x027d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0281  */
    /* JADX WARN: Code duplicated, block: B:200:0x028b  */
    /* JADX WARN: Code duplicated, block: B:201:0x028f  */
    /* JADX WARN: Code duplicated, block: B:204:0x0299  */
    /* JADX WARN: Code duplicated, block: B:205:0x029d  */
    /* JADX WARN: Code duplicated, block: B:208:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:209:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:212:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:213:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:216:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:217:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:220:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:221:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:224:0x02df  */
    /* JADX WARN: Code duplicated, block: B:225:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:228:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:229:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:232:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:233:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:236:0x0309  */
    /* JADX WARN: Code duplicated, block: B:237:0x030d  */
    /* JADX WARN: Code duplicated, block: B:240:0x0317  */
    /* JADX WARN: Code duplicated, block: B:241:0x031b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0325  */
    /* JADX WARN: Code duplicated, block: B:245:0x0329  */
    /* JADX WARN: Code duplicated, block: B:248:0x0333  */
    /* JADX WARN: Code duplicated, block: B:249:0x0337  */
    /* JADX WARN: Code duplicated, block: B:252:0x0341  */
    /* JADX WARN: Code duplicated, block: B:253:0x0345  */
    /* JADX WARN: Code duplicated, block: B:256:0x034f  */
    /* JADX WARN: Code duplicated, block: B:257:0x0353  */
    /* JADX WARN: Code duplicated, block: B:260:0x035d  */
    /* JADX WARN: Code duplicated, block: B:261:0x0361  */
    /* JADX WARN: Code duplicated, block: B:264:0x036b  */
    /* JADX WARN: Code duplicated, block: B:265:0x036f  */
    /* JADX WARN: Code duplicated, block: B:268:0x0379  */
    /* JADX WARN: Code duplicated, block: B:269:0x037d  */
    /* JADX WARN: Code duplicated, block: B:272:0x0387  */
    /* JADX WARN: Code duplicated, block: B:273:0x038b  */
    /* JADX WARN: Code duplicated, block: B:276:0x0395  */
    /* JADX WARN: Code duplicated, block: B:277:0x0399  */
    /* JADX WARN: Code duplicated, block: B:280:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:281:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:284:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:285:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:288:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:289:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:292:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:293:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:296:0x03db  */
    /* JADX WARN: Code duplicated, block: B:297:0x03df  */
    /* JADX WARN: Code duplicated, block: B:300:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:301:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:304:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:305:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:308:0x0405  */
    /* JADX WARN: Code duplicated, block: B:309:0x0409  */
    /* JADX WARN: Code duplicated, block: B:312:0x0413  */
    /* JADX WARN: Code duplicated, block: B:313:0x0417  */
    /* JADX WARN: Code duplicated, block: B:316:0x0421  */
    /* JADX WARN: Code duplicated, block: B:317:0x0425  */
    /* JADX WARN: Code duplicated, block: B:320:0x042f  */
    /* JADX WARN: Code duplicated, block: B:321:0x0433  */
    /* JADX WARN: Code duplicated, block: B:324:0x043d  */
    /* JADX WARN: Code duplicated, block: B:325:0x0441  */
    /* JADX WARN: Code duplicated, block: B:328:0x044b  */
    /* JADX WARN: Code duplicated, block: B:329:0x044f  */
    /* JADX WARN: Code duplicated, block: B:332:0x0459  */
    /* JADX WARN: Code duplicated, block: B:333:0x045d  */
    /* JADX WARN: Code duplicated, block: B:336:0x0467  */
    /* JADX WARN: Code duplicated, block: B:337:0x046b  */
    /* JADX WARN: Code duplicated, block: B:340:0x0475  */
    /* JADX WARN: Code duplicated, block: B:341:0x0479  */
    /* JADX WARN: Code duplicated, block: B:344:0x0483  */
    /* JADX WARN: Code duplicated, block: B:345:0x0487  */
    /* JADX WARN: Code duplicated, block: B:348:0x0491  */
    /* JADX WARN: Code duplicated, block: B:349:0x0495  */
    /* JADX WARN: Code duplicated, block: B:352:0x049f  */
    /* JADX WARN: Code duplicated, block: B:353:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:356:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:357:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:360:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:361:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:364:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:365:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:368:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:369:0x04db  */
    /* JADX WARN: Code duplicated, block: B:372:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:373:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:376:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:377:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:380:0x0501  */
    /* JADX WARN: Code duplicated, block: B:381:0x0505  */
    /* JADX WARN: Code duplicated, block: B:384:0x050f  */
    /* JADX WARN: Code duplicated, block: B:385:0x0513  */
    /* JADX WARN: Code duplicated, block: B:388:0x051d  */
    /* JADX WARN: Code duplicated, block: B:389:0x0521  */
    /* JADX WARN: Code duplicated, block: B:392:0x052b  */
    /* JADX WARN: Code duplicated, block: B:393:0x052f  */
    /* JADX WARN: Code duplicated, block: B:396:0x0539  */
    /* JADX WARN: Code duplicated, block: B:397:0x053d  */
    /* JADX WARN: Code duplicated, block: B:400:0x0547  */
    /* JADX WARN: Code duplicated, block: B:401:0x054b  */
    /* JADX WARN: Code duplicated, block: B:404:0x0555  */
    /* JADX WARN: Code duplicated, block: B:405:0x0559  */
    /* JADX WARN: Code duplicated, block: B:408:0x0563  */
    /* JADX WARN: Code duplicated, block: B:409:0x0567  */
    /* JADX WARN: Code duplicated, block: B:412:0x0571  */
    /* JADX WARN: Code duplicated, block: B:413:0x0575  */
    /* JADX WARN: Code duplicated, block: B:416:0x057f  */
    /* JADX WARN: Code duplicated, block: B:417:0x0583  */
    /* JADX WARN: Code duplicated, block: B:420:0x058d  */
    /* JADX WARN: Code duplicated, block: B:421:0x0591  */
    /* JADX WARN: Code duplicated, block: B:424:0x059b  */
    /* JADX WARN: Code duplicated, block: B:425:0x059f  */
    /* JADX WARN: Code duplicated, block: B:428:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:429:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:432:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:433:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:436:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:437:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:440:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:441:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:444:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:445:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:448:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:449:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:452:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:453:0x0601  */
    /* JADX WARN: Code duplicated, block: B:456:0x060b  */
    /* JADX WARN: Code duplicated, block: B:457:0x060f  */
    /* JADX WARN: Code duplicated, block: B:460:0x0619  */
    /* JADX WARN: Code duplicated, block: B:461:0x061d  */
    /* JADX WARN: Code duplicated, block: B:464:0x0627  */
    /* JADX WARN: Code duplicated, block: B:465:0x062b  */
    /* JADX WARN: Code duplicated, block: B:468:0x0635  */
    /* JADX WARN: Code duplicated, block: B:469:0x0639  */
    /* JADX WARN: Code duplicated, block: B:472:0x0643  */
    /* JADX WARN: Code duplicated, block: B:473:0x0647  */
    /* JADX WARN: Code duplicated, block: B:476:0x0651  */
    /* JADX WARN: Code duplicated, block: B:477:0x0655  */
    /* JADX WARN: Code duplicated, block: B:480:0x065f  */
    /* JADX WARN: Code duplicated, block: B:481:0x0663  */
    /* JADX WARN: Code duplicated, block: B:484:0x066d  */
    /* JADX WARN: Code duplicated, block: B:485:0x0671  */
    /* JADX WARN: Code duplicated, block: B:488:0x067b  */
    /* JADX WARN: Code duplicated, block: B:489:0x067f  */
    /* JADX WARN: Code duplicated, block: B:492:0x0689  */
    /* JADX WARN: Code duplicated, block: B:493:0x068d  */
    /* JADX WARN: Code duplicated, block: B:496:0x0697  */
    /* JADX WARN: Code duplicated, block: B:497:0x069b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:500:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:501:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:504:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:505:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:508:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:509:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:512:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:513:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:516:0x06db  */
    /* JADX WARN: Code duplicated, block: B:517:0x06de  */
    /* JADX WARN: Code duplicated, block: B:520:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:521:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:524:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:525:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:528:0x0704  */
    /* JADX WARN: Code duplicated, block: B:529:0x0708  */
    /* JADX WARN: Code duplicated, block: B:532:0x0712  */
    /* JADX WARN: Code duplicated, block: B:533:0x0716  */
    /* JADX WARN: Code duplicated, block: B:536:0x0720  */
    /* JADX WARN: Code duplicated, block: B:537:0x0724  */
    /* JADX WARN: Code duplicated, block: B:540:0x072e  */
    /* JADX WARN: Code duplicated, block: B:541:0x0732  */
    /* JADX WARN: Code duplicated, block: B:544:0x073c  */
    /* JADX WARN: Code duplicated, block: B:545:0x0740  */
    /* JADX WARN: Code duplicated, block: B:548:0x074a  */
    /* JADX WARN: Code duplicated, block: B:549:0x074e  */
    /* JADX WARN: Code duplicated, block: B:552:0x0758  */
    /* JADX WARN: Code duplicated, block: B:553:0x075c  */
    /* JADX WARN: Code duplicated, block: B:556:0x0766  */
    /* JADX WARN: Code duplicated, block: B:557:0x076a  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:560:0x0774  */
    /* JADX WARN: Code duplicated, block: B:561:0x0778  */
    /* JADX WARN: Code duplicated, block: B:564:0x0782  */
    /* JADX WARN: Code duplicated, block: B:565:0x0786  */
    /* JADX WARN: Code duplicated, block: B:568:0x0790  */
    /* JADX WARN: Code duplicated, block: B:569:0x0794  */
    /* JADX WARN: Code duplicated, block: B:572:0x079e  */
    /* JADX WARN: Code duplicated, block: B:573:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:576:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:577:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f A[Catch: all -> 0x086e, TRY_LEAVE, TryCatch #0 {all -> 0x086e, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x001f, B:637:0x0869, B:52:0x0090, B:57:0x009f, B:621:0x083a, B:640:0x0870), top: B:645:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:580:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:581:0x07be  */
    /* JADX WARN: Code duplicated, block: B:584:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:585:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:588:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:589:0x07da  */
    /* JADX WARN: Code duplicated, block: B:592:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:595:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:596:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:599:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:600:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:603:0x0806  */
    /* JADX WARN: Code duplicated, block: B:604:0x0808  */
    /* JADX WARN: Code duplicated, block: B:607:0x0812  */
    /* JADX WARN: Code duplicated, block: B:608:0x0814  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:611:0x081e  */
    /* JADX WARN: Code duplicated, block: B:612:0x0820  */
    /* JADX WARN: Code duplicated, block: B:615:0x082a  */
    /* JADX WARN: Code duplicated, block: B:616:0x082c  */
    /* JADX WARN: Code duplicated, block: B:619:0x0836  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:621:0x083a A[Catch: all -> 0x086e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x086e, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x001f, B:637:0x0869, B:52:0x0090, B:57:0x009f, B:621:0x083a, B:640:0x0870), top: B:645:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:624:0x0846  */
    /* JADX WARN: Code duplicated, block: B:625:0x0848  */
    /* JADX WARN: Code duplicated, block: B:628:0x0851  */
    /* JADX WARN: Code duplicated, block: B:631:0x085a  */
    /* JADX WARN: Code duplicated, block: B:632:0x085c  */
    /* JADX WARN: Code duplicated, block: B:635:0x0865  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:655:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:660:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:690:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:700:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:708:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:710:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:716:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:720:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:721:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:722:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:723:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:724:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:725:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:726:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:730:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:733:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:734:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:735:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:736:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:737:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:738:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:739:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:740:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:741:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:745:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:746:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:747:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:748:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:749:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:750:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:751:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:752:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:753:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:754:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:755:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:756:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:757:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:758:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:759:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:760:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:761:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:762:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:763:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:764:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:765:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:766:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:767:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:768:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:769:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00de  */
    /* JADX WARN: Code duplicated, block: B:770:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:771:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:772:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:773:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:774:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:775:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:776:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:777:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:778:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:779:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:780:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:781:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:782:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:783:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:784:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:785:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:786:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:787:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:788:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:789:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:790:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:791:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:792:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:793:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:794:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:795:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:796:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:797:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:89:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x0112  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:96:0x011f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0123  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public static boolean o0(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 3090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.h.o0(java.lang.String):boolean");
    }

    public static int p0(com.google.android.exoplayer2.mediacodec.l lVar, o0 o0Var) {
        int iF;
        int iIntValue;
        int i2 = o0Var.q;
        int i3 = o0Var.r;
        if (i2 == -1 || i3 == -1) {
            return -1;
        }
        String str = o0Var.f18089l;
        if ("video/dolby-vision".equals(str)) {
            Pair pairD = com.google.android.exoplayer2.mediacodec.s.d(o0Var);
            str = (pairD == null || !((iIntValue = ((Integer) pairD.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.getClass();
        int i4 = 4;
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iF = i2 * i3;
                i4 = 2;
                return (iF * 3) / (i4 * 2);
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iF = i2 * i3;
                return (iF * 3) / (i4 * 2);
            case "video/avc":
                String str2 = x.f19761d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(x.f19760c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && lVar.f17944f)))) {
                    return -1;
                }
                iF = x.f(i3, 16) * x.f(i2, 16) * 256;
                i4 = 2;
                return (iF * 3) / (i4 * 2);
            default:
                return -1;
        }
    }

    public static ImmutableList q0(com.google.android.exoplayer2.mediacodec.o oVar, o0 o0Var, boolean z, boolean z2) {
        String str = o0Var.f18089l;
        if (str == null) {
            return ImmutableList.m();
        }
        oVar.getClass();
        List listE = com.google.android.exoplayer2.mediacodec.s.e(str, z, z2);
        String strB = com.google.android.exoplayer2.mediacodec.s.b(o0Var);
        if (strB == null) {
            return ImmutableList.j(listE);
        }
        List listE2 = com.google.android.exoplayer2.mediacodec.s.e(strB, z, z2);
        int i2 = ImmutableList.b;
        l0 l0Var = new l0();
        l0Var.J(listE);
        l0Var.J(listE2);
        return l0Var.K();
    }

    public static int r0(com.google.android.exoplayer2.mediacodec.l lVar, o0 o0Var) {
        int i2 = o0Var.f18090m;
        List list = o0Var.n;
        if (i2 == -1) {
            return p0(lVar, o0Var);
        }
        int size = list.size();
        int length = 0;
        for (int i3 = 0; i3 < size; i3++) {
            length += ((byte[]) list.get(i3)).length;
        }
        return o0Var.f18090m + length;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final com.google.android.exoplayer2.decoder.g A(com.google.android.exoplayer2.mediacodec.l lVar, o0 o0Var, o0 o0Var2) {
        com.google.android.exoplayer2.decoder.g gVarB = lVar.b(o0Var, o0Var2);
        int i2 = gVarB.f17165e;
        int i3 = o0Var2.q;
        com.google.android.exoplayer2.audio.d dVar = this.s2;
        if (i3 > dVar.f16956a || o0Var2.r > dVar.b) {
            i2 |= 256;
        }
        if (r0(lVar, o0Var2) > this.s2.f16957c) {
            i2 |= 64;
        }
        int i4 = i2;
        return new com.google.android.exoplayer2.decoder.g(lVar.f17940a, o0Var, o0Var2, i4 != 0 ? 0 : gVarB.f17164d, i4);
    }

    public final void A0(long j2) {
        com.google.android.exoplayer2.decoder.d dVar = this.h2;
        dVar.f17153k += j2;
        dVar.f17154l++;
        this.K2 += j2;
        this.L2++;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final MediaCodecDecoderException B(IllegalStateException illegalStateException, com.google.android.exoplayer2.mediacodec.l lVar) {
        Surface surface = this.v2;
        MediaCodecVideoDecoderException mediaCodecVideoDecoderException = new MediaCodecVideoDecoderException(illegalStateException, lVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return mediaCodecVideoDecoderException;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final boolean J() {
        return this.R2 && x.f19759a < 23;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final float K(float f2, o0[] o0VarArr) {
        float fMax = -1.0f;
        for (o0 o0Var : o0VarArr) {
            float f3 = o0Var.s;
            if (f3 != -1.0f) {
                fMax = Math.max(fMax, f3);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final ArrayList L(com.google.android.exoplayer2.mediacodec.o oVar, o0 o0Var, boolean z) {
        return com.google.android.exoplayer2.mediacodec.s.g(q0(oVar, o0Var, z, this.R2), o0Var);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0177  */
    @Override // com.google.android.exoplayer2.mediacodec.n
    public final com.google.android.exoplayer2.mediacodec.i M(com.google.android.exoplayer2.mediacodec.l lVar, o0 o0Var, MediaCrypto mediaCrypto, float f2) {
        com.google.android.exoplayer2.mediacodec.i iVar;
        int i2;
        b bVar;
        com.google.android.exoplayer2.audio.d dVar;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        byte b;
        boolean z;
        Pair pairD;
        int iP0;
        DummySurface dummySurface = this.w2;
        if (dummySurface != null && dummySurface.f19781a != lVar.f17944f) {
            if (this.v2 == dummySurface) {
                this.v2 = null;
            }
            dummySurface.release();
            this.w2 = null;
        }
        String str = lVar.f17941c;
        o0[] o0VarArr = this.f17184h;
        o0VarArr.getClass();
        int i3 = o0Var.q;
        float f3 = o0Var.s;
        int i4 = o0Var.r;
        b bVar2 = o0Var.x;
        int iR0 = r0(lVar, o0Var);
        if (o0VarArr.length == 1) {
            if (iR0 != -1 && (iP0 = p0(lVar, o0Var)) != -1) {
                iR0 = Math.min((int) (iR0 * 1.5f), iP0);
            }
            dVar = new com.google.android.exoplayer2.audio.d(i3, i4, iR0);
            iVar = null;
            i2 = i4;
            bVar = bVar2;
        } else {
            iVar = null;
            int iMax = i3;
            int iMax2 = i4;
            int i5 = 0;
            boolean z2 = false;
            for (int length = o0VarArr.length; i5 < length; length = length) {
                o0 o0Var2 = o0VarArr[i5];
                int i6 = i5;
                if (bVar2 != null && o0Var2.x == null) {
                    n0 n0VarA = o0Var2.a();
                    n0VarA.w = bVar2;
                    o0Var2 = new o0(n0VarA);
                }
                com.google.android.exoplayer2.decoder.g gVarB = lVar.b(o0Var, o0Var2);
                o0[] o0VarArr2 = o0VarArr;
                int i7 = o0Var2.r;
                if (gVarB.f17164d != 0) {
                    int i8 = o0Var2.q;
                    b = -1;
                    z2 |= i8 == -1 || i7 == -1;
                    iMax = Math.max(iMax, i8);
                    iMax2 = Math.max(iMax2, i7);
                    iR0 = Math.max(iR0, r0(lVar, o0Var2));
                } else {
                    b = -1;
                }
                i5 = i6 + 1;
                o0VarArr = o0VarArr2;
            }
            if (z2) {
                StringBuilder sb = new StringBuilder(66);
                sb.append("Resolutions unknown. Codec max resolution: ");
                sb.append(iMax);
                sb.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
                sb.append(iMax2);
                LogInstrumentation.w("MediaCodecVideoRenderer", sb.toString());
                boolean z3 = i4 > i3;
                int i9 = z3 ? i4 : i3;
                boolean z4 = z3;
                int i10 = z3 ? i3 : i4;
                float f4 = i10 / i9;
                bVar = bVar2;
                int i11 = 0;
                while (true) {
                    if (i11 < 9) {
                        int i12 = V2[i11];
                        int i13 = i11;
                        int i14 = (int) (i12 * f4);
                        if (i12 > i9 && i14 > i10) {
                            int i15 = i10;
                            int i16 = i9;
                            if (x.f19759a >= 21) {
                                int i17 = z4 ? i14 : i12;
                                if (!z4) {
                                    i12 = i14;
                                }
                                MediaCodecInfo.CodecCapabilities codecCapabilities = lVar.f17942d;
                                if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                                    point = null;
                                } else {
                                    int widthAlignment = videoCapabilities.getWidthAlignment();
                                    int heightAlignment = videoCapabilities.getHeightAlignment();
                                    point = new Point(x.f(i17, widthAlignment) * widthAlignment, x.f(i12, heightAlignment) * heightAlignment);
                                }
                                i2 = i4;
                                if (!lVar.e(f3, point.x, point.y)) {
                                    i11 = i13 + 1;
                                    i4 = i2;
                                    i10 = i15;
                                    i9 = i16;
                                }
                            } else {
                                i2 = i4;
                                try {
                                    int iF = x.f(i12, 16) * 16;
                                    int iF2 = x.f(i14, 16) * 16;
                                    if (iF * iF2 <= com.google.android.exoplayer2.mediacodec.s.j()) {
                                        int i18 = z4 ? iF2 : iF;
                                        if (!z4) {
                                            iF = iF2;
                                        }
                                        point = new Point(i18, iF);
                                    } else {
                                        i11 = i13 + 1;
                                        i4 = i2;
                                        i10 = i15;
                                        i9 = i16;
                                    }
                                } catch (MediaCodecUtil$DecoderQueryException unused) {
                                    point = null;
                                }
                            }
                        }
                        if (point != null) {
                            iMax = Math.max(iMax, point.x);
                            iMax2 = Math.max(iMax2, point.y);
                            n0 n0VarA2 = o0Var.a();
                            n0VarA2.p = iMax;
                            n0VarA2.q = iMax2;
                            iR0 = Math.max(iR0, p0(lVar, new o0(n0VarA2)));
                            StringBuilder sb2 = new StringBuilder(57);
                            sb2.append("Codec max resolution adjusted to: ");
                            sb2.append(iMax);
                            sb2.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
                            sb2.append(iMax2);
                            LogInstrumentation.w("MediaCodecVideoRenderer", sb2.toString());
                        }
                    }
                    i2 = i4;
                    point = null;
                    if (point != null) {
                        iMax = Math.max(iMax, point.x);
                        iMax2 = Math.max(iMax2, point.y);
                        n0 n0VarA3 = o0Var.a();
                        n0VarA3.p = iMax;
                        n0VarA3.q = iMax2;
                        iR0 = Math.max(iR0, p0(lVar, new o0(n0VarA3)));
                        StringBuilder sb3 = new StringBuilder(57);
                        sb3.append("Codec max resolution adjusted to: ");
                        sb3.append(iMax);
                        sb3.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
                        sb3.append(iMax2);
                        LogInstrumentation.w("MediaCodecVideoRenderer", sb3.toString());
                    }
                }
            } else {
                i2 = i4;
                bVar = bVar2;
            }
            dVar = new com.google.android.exoplayer2.audio.d(iMax, iMax2, iR0);
        }
        this.s2 = dVar;
        int i19 = this.R2 ? this.S2 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(ComposeSessionReplayConstants.CSS.WIDTH, i3);
        mediaFormat.setInteger(ComposeSessionReplayConstants.CSS.HEIGHT, i2);
        com.google.android.exoplayer2.util.c.s(mediaFormat, o0Var.n);
        if (f3 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f3);
        }
        com.google.android.exoplayer2.util.c.r(mediaFormat, "rotation-degrees", o0Var.t);
        if (bVar != null) {
            b bVar3 = bVar;
            com.google.android.exoplayer2.util.c.r(mediaFormat, "color-transfer", bVar3.f19789c);
            com.google.android.exoplayer2.util.c.r(mediaFormat, "color-standard", bVar3.f19788a);
            com.google.android.exoplayer2.util.c.r(mediaFormat, "color-range", bVar3.b);
            byte[] bArr = bVar3.f19790d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(o0Var.f18089l) && (pairD = com.google.android.exoplayer2.mediacodec.s.d(o0Var)) != null) {
            com.google.android.exoplayer2.util.c.r(mediaFormat, "profile", ((Integer) pairD.first).intValue());
        }
        mediaFormat.setInteger("max-width", dVar.f16956a);
        mediaFormat.setInteger("max-height", dVar.b);
        com.google.android.exoplayer2.util.c.r(mediaFormat, "max-input-size", dVar.f16957c);
        if (x.f19759a >= 23) {
            mediaFormat.setInteger(HexAttribute.HEX_ATTR_THREAD_PRI, 0);
            if (f2 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f2);
            }
        }
        if (this.r2) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i19 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i19);
        }
        if (this.v2 == null) {
            if (!x0(lVar)) {
                kotlinx.io.a.z();
                return iVar;
            }
            if (this.w2 == null) {
                this.w2 = DummySurface.c(this.m2, lVar.f17944f);
            }
            this.v2 = this.w2;
        }
        return new com.google.android.exoplayer2.mediacodec.i(lVar, mediaFormat, o0Var, this.v2, mediaCrypto);
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void N(com.google.android.exoplayer2.decoder.e eVar) {
        if (this.u2) {
            ByteBuffer byteBuffer = eVar.f17159g;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && b3 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    com.google.android.exoplayer2.mediacodec.k kVar = this.J;
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    kVar.n(bundle);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void R(Exception exc) {
        com.google.android.exoplayer2.util.b.d("MediaCodecVideoRenderer", "Video codec error", exc);
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
        Handler handler = (Handler) aVar.b;
        if (handler != null) {
            handler.post(new androidx.work.impl.utils.c(19, aVar, exc));
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void S(long j2, long j3, String str) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
        Handler handler = (Handler) aVar.b;
        if (handler != null) {
            str2 = str;
            handler.post(new com.google.android.exoplayer2.audio.m(aVar, str2, j2, j3, 1));
        } else {
            str2 = str;
        }
        this.t2 = o0(str2);
        com.google.android.exoplayer2.mediacodec.l lVar = this.Q;
        lVar.getClass();
        boolean z = false;
        if (x.f19759a >= 29 && "video/x-vnd.on2.vp9".equals(lVar.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = lVar.f17942d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        this.u2 = z;
        if (x.f19759a < 23 || !this.R2) {
            return;
        }
        com.google.android.exoplayer2.mediacodec.k kVar = this.J;
        kVar.getClass();
        this.T2 = new g(this, kVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void T(String str) {
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
        Handler handler = (Handler) aVar.b;
        if (handler != null) {
            handler.post(new androidx.work.impl.utils.c(18, aVar, str));
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final com.google.android.exoplayer2.decoder.g U(in.swiggy.android.widget.compact.item.compose.factory.j jVar) {
        com.google.android.exoplayer2.decoder.g gVarU = super.U(jVar);
        o0 o0Var = (o0) jVar.f69688c;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
        Handler handler = (Handler) aVar.b;
        if (handler != null) {
            handler.post(new androidx.camera.camera2.internal.compat.g(24, aVar, o0Var, gVarU));
        }
        return gVarU;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void V(o0 o0Var, MediaFormat mediaFormat) {
        com.google.android.exoplayer2.mediacodec.k kVar = this.J;
        if (kVar != null) {
            kVar.d(this.y2);
        }
        if (this.R2) {
            this.M2 = o0Var.q;
            this.N2 = o0Var.r;
        } else {
            mediaFormat.getClass();
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.M2 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger(ComposeSessionReplayConstants.CSS.WIDTH);
            this.N2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger(ComposeSessionReplayConstants.CSS.HEIGHT);
        }
        float f2 = o0Var.u;
        this.P2 = f2;
        int i2 = x.f19759a;
        int i3 = o0Var.t;
        if (i2 < 21) {
            this.O2 = i3;
        } else if (i3 == 90 || i3 == 270) {
            int i4 = this.M2;
            this.M2 = this.N2;
            this.N2 = i4;
            this.P2 = 1.0f / f2;
        }
        float f3 = o0Var.s;
        q qVar = this.n2;
        qVar.f19829f = f3;
        e eVar = qVar.f19825a;
        eVar.f19803a.c();
        eVar.b.c();
        eVar.f19804c = false;
        eVar.f19805d = -9223372036854775807L;
        eVar.f19806e = 0;
        qVar.b();
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void W(long j2) {
        super.W(j2);
        if (this.R2) {
            return;
        }
        this.H2--;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void X() {
        n0();
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void Y(com.google.android.exoplayer2.decoder.e eVar) {
        boolean z = this.R2;
        if (!z) {
            this.H2++;
        }
        if (x.f19759a >= 23 || !z) {
            return;
        }
        long j2 = eVar.f17158f;
        m0(j2);
        u0();
        this.h2.f17147e++;
        t0();
        W(j2);
    }

    /* JADX WARN: Failed to calculate best type for var: r10v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v9 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v10 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v14 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v15 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v5 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v7 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v9 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r30v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 'this'  ??, new type: com.google.android.exoplayer2.video.h
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r33v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r40v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v3 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r40v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r40v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v5 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v18 ??, new type: com.google.android.exoplayer2.video.l
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v22 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v24 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v25 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v26 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v6 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v7 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v13 ??, new type: com.google.android.exoplayer2.video.l
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v15 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v16 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v17 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v18 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v19 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v20 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v21 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v10 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v13 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r30v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r30v0 'this'  ??, new type: com.google.android.exoplayer2.video.h
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r33v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // com.google.android.exoplayer2.mediacodec.n
    public final boolean a0(long r31, long r33, com.google.android.exoplayer2.mediacodec.k r35, java.nio.ByteBuffer r36, int r37, int r38, int r39, long r40, boolean r42, boolean r43, com.google.android.exoplayer2.o0 r44) {
        /*
            Method dump skipped, instruction units count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.h.a0(long, long, com.google.android.exoplayer2.mediacodec.k, java.nio.ByteBuffer, int, int, int, long, boolean, boolean, com.google.android.exoplayer2.o0):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.exoplayer2.mediacodec.k] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r12v9, types: [com.google.android.exoplayer2.video.DummySurface] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.q1
    public final void b(int i2, Object obj) {
        Handler handler;
        Handler handler2;
        int iIntValue;
        q qVar = this.n2;
        if (i2 != 1) {
            if (i2 == 7) {
                this.U2 = (l) obj;
                return;
            }
            if (i2 == 10) {
                int iIntValue2 = ((Integer) obj).intValue();
                if (this.S2 != iIntValue2) {
                    this.S2 = iIntValue2;
                    if (this.R2) {
                        c0();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i2 != 4) {
                if (i2 == 5 && qVar.f19833j != (iIntValue = ((Integer) obj).intValue())) {
                    qVar.f19833j = iIntValue;
                    qVar.c(true);
                    return;
                }
                return;
            }
            int iIntValue3 = ((Integer) obj).intValue();
            this.y2 = iIntValue3;
            com.google.android.exoplayer2.mediacodec.k kVar = this.J;
            if (kVar != null) {
                kVar.d(iIntValue3);
                return;
            }
            return;
        }
        ?? C = obj instanceof Surface ? (Surface) obj : 0;
        if (C == 0) {
            DummySurface dummySurface = this.w2;
            if (dummySurface != null) {
                C = dummySurface;
            } else {
                com.google.android.exoplayer2.mediacodec.l lVar = this.Q;
                if (lVar != null && x0(lVar)) {
                    C = DummySurface.c(this.m2, lVar.f17944f);
                    this.w2 = C;
                }
            }
        }
        Surface surface = this.v2;
        int i3 = 17;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
        if (surface == C) {
            if (C == 0 || C == this.w2) {
                return;
            }
            u uVar = this.Q2;
            if (uVar != null && (handler = (Handler) aVar.b) != null) {
                handler.post(new androidx.work.impl.utils.c(i3, aVar, uVar));
            }
            if (this.x2) {
                Surface surface2 = this.v2;
                Handler handler3 = (Handler) aVar.b;
                if (handler3 != null) {
                    handler3.post(new s(SystemClock.elapsedRealtime(), aVar, surface2, 0));
                    return;
                }
                return;
            }
            return;
        }
        this.v2 = C;
        qVar.getClass();
        ?? r11 = C instanceof DummySurface ? 0 : C;
        if (qVar.f19828e != r11) {
            qVar.a();
            qVar.f19828e = r11;
            qVar.c(true);
        }
        this.x2 = false;
        int i4 = this.f17182f;
        ?? r0 = this.J;
        if (r0 != 0) {
            if (x.f19759a < 23 || C == 0 || this.t2) {
                c0();
                P();
            } else {
                r0.j(C);
            }
        }
        if (C == 0 || C == this.w2) {
            this.Q2 = null;
            n0();
            return;
        }
        u uVar2 = this.Q2;
        if (uVar2 != null && (handler2 = (Handler) aVar.b) != null) {
            handler2.post(new androidx.work.impl.utils.c(i3, aVar, uVar2));
        }
        n0();
        if (i4 == 2) {
            long j2 = this.p2;
            this.D2 = j2 > 0 ? SystemClock.elapsedRealtime() + j2 : -9223372036854775807L;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void e0() {
        super.e0();
        this.H2 = 0;
    }

    @Override // com.google.android.exoplayer2.e
    public final String h() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final boolean h0(com.google.android.exoplayer2.mediacodec.l lVar) {
        return this.v2 != null || x0(lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.mediacodec.n
    public final int j0(com.google.android.exoplayer2.mediacodec.o oVar, o0 o0Var) {
        boolean z;
        int i2 = 0;
        if (!com.google.android.exoplayer2.util.m.l(o0Var.f18089l)) {
            return com.google.android.exoplayer2.e.e(0, 0, 0);
        }
        boolean z2 = o0Var.o != null;
        ImmutableList immutableListQ0 = q0(oVar, o0Var, z2, false);
        if (z2 && immutableListQ0.isEmpty()) {
            immutableListQ0 = q0(oVar, o0Var, false, false);
        }
        if (immutableListQ0.isEmpty()) {
            return com.google.android.exoplayer2.e.e(1, 0, 0);
        }
        int i3 = o0Var.E;
        if (i3 != 0 && i3 != 2) {
            return com.google.android.exoplayer2.e.e(2, 0, 0);
        }
        com.google.android.exoplayer2.mediacodec.l lVar = (com.google.android.exoplayer2.mediacodec.l) immutableListQ0.get(0);
        boolean zC = lVar.c(o0Var);
        if (!zC) {
            int i4 = 1;
            while (true) {
                if (i4 >= immutableListQ0.size()) {
                    z = true;
                    break;
                }
                com.google.android.exoplayer2.mediacodec.l lVar2 = (com.google.android.exoplayer2.mediacodec.l) immutableListQ0.get(i4);
                if (lVar2.c(o0Var)) {
                    z = false;
                    zC = true;
                    lVar = lVar2;
                    break;
                }
                i4++;
            }
        } else {
            z = true;
            break;
        }
        int i5 = zC ? 4 : 3;
        int i6 = lVar.d(o0Var) ? 16 : 8;
        int i7 = lVar.f17945g ? 64 : 0;
        int i8 = z ? 128 : 0;
        if (zC) {
            ImmutableList immutableListQ1 = q0(oVar, o0Var, z2, true);
            if (!immutableListQ1.isEmpty()) {
                com.google.android.exoplayer2.mediacodec.l lVar3 = (com.google.android.exoplayer2.mediacodec.l) com.google.android.exoplayer2.mediacodec.s.g(immutableListQ1, o0Var).get(0);
                if (lVar3.c(o0Var) && lVar3.d(o0Var)) {
                    i2 = 32;
                }
            }
        }
        return i5 | i6 | i2 | i7 | i8;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n, com.google.android.exoplayer2.e
    public final boolean k() {
        DummySurface dummySurface;
        if (super.k() && (this.z2 || (((dummySurface = this.w2) != null && this.v2 == dummySurface) || this.J == null || this.R2))) {
            this.D2 = -9223372036854775807L;
            return true;
        }
        if (this.D2 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.D2) {
            return true;
        }
        this.D2 = -9223372036854775807L;
        return false;
    }

    @Override // com.google.android.exoplayer2.e
    public final void l() {
        com.google.android.exoplayer2.decoder.d dVar;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
        this.Q2 = null;
        n0();
        int i2 = 0;
        this.x2 = false;
        this.T2 = null;
        try {
            this.A = null;
            this.i2 = -9223372036854775807L;
            this.j2 = -9223372036854775807L;
            this.k2 = 0;
            H();
            dVar = this.h2;
            aVar.getClass();
            synchronized (dVar) {
            }
        } finally {
            dVar = this.h2;
            aVar.getClass();
            synchronized (dVar) {
                Handler handler = (Handler) aVar.b;
                if (handler != null) {
                    handler.post(new t(aVar, dVar, i2));
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final void m(boolean z, boolean z2) {
        this.h2 = new com.google.android.exoplayer2.decoder.d();
        u1 u1Var = this.f17179c;
        u1Var.getClass();
        boolean z3 = u1Var.f19324a;
        int i2 = 1;
        com.google.android.exoplayer2.util.c.i((z3 && this.S2 == 0) ? false : true);
        if (this.R2 != z3) {
            this.R2 = z3;
            c0();
        }
        com.google.android.exoplayer2.decoder.d dVar = this.h2;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
        Handler handler = (Handler) aVar.b;
        if (handler != null) {
            handler.post(new t(aVar, dVar, i2));
        }
        this.A2 = z2;
        this.B2 = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n, com.google.android.exoplayer2.e
    public final void n(long j2, boolean z) {
        super.n(j2, z);
        n0();
        q qVar = this.n2;
        qVar.f19836m = 0L;
        qVar.p = -1L;
        qVar.n = -1L;
        this.I2 = -9223372036854775807L;
        this.C2 = -9223372036854775807L;
        this.G2 = 0;
        if (!z) {
            this.D2 = -9223372036854775807L;
        } else {
            long j3 = this.p2;
            this.D2 = j3 > 0 ? SystemClock.elapsedRealtime() + j3 : -9223372036854775807L;
        }
    }

    public final void n0() {
        com.google.android.exoplayer2.mediacodec.k kVar;
        this.z2 = false;
        if (x.f19759a < 23 || !this.R2 || (kVar = this.J) == null) {
            return;
        }
        this.T2 = new g(this, kVar);
    }

    @Override // com.google.android.exoplayer2.e
    public final void o() {
        try {
            try {
                C();
                c0();
                i.c cVar = this.D;
                if (cVar != null) {
                    cVar.I(null);
                }
                this.D = null;
                DummySurface dummySurface = this.w2;
                if (dummySurface != null) {
                    if (this.v2 == dummySurface) {
                        this.v2 = null;
                    }
                    dummySurface.release();
                    this.w2 = null;
                }
            } catch (Throwable th) {
                i.c cVar2 = this.D;
                if (cVar2 != null) {
                    cVar2.I(null);
                }
                this.D = null;
                throw th;
            }
        } catch (Throwable th2) {
            DummySurface dummySurface2 = this.w2;
            if (dummySurface2 != null) {
                if (this.v2 == dummySurface2) {
                    this.v2 = null;
                }
                dummySurface2.release();
                this.w2 = null;
            }
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final void p() {
        this.F2 = 0;
        this.E2 = SystemClock.elapsedRealtime();
        this.J2 = SystemClock.elapsedRealtime() * 1000;
        this.K2 = 0L;
        this.L2 = 0;
        q qVar = this.n2;
        qVar.f19827d = true;
        qVar.f19836m = 0L;
        qVar.p = -1L;
        qVar.n = -1L;
        n nVar = qVar.b;
        if (nVar != null) {
            p pVar = qVar.f19826c;
            pVar.getClass();
            pVar.b.sendEmptyMessage(1);
            nVar.i(new androidx.camera.core.b0(qVar, 28));
        }
        qVar.c(false);
    }

    @Override // com.google.android.exoplayer2.e
    public final void q() {
        this.D2 = -9223372036854775807L;
        s0();
        int i2 = this.L2;
        if (i2 != 0) {
            long j2 = this.K2;
            in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
            Handler handler = (Handler) aVar.b;
            if (handler != null) {
                handler.post(new r(aVar, j2, i2));
            }
            this.K2 = 0L;
            this.L2 = 0;
        }
        q qVar = this.n2;
        qVar.f19827d = false;
        n nVar = qVar.b;
        if (nVar != null) {
            nVar.unregister();
            p pVar = qVar.f19826c;
            pVar.getClass();
            pVar.b.sendEmptyMessage(2);
        }
        qVar.a();
    }

    public final void s0() {
        if (this.F2 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = jElapsedRealtime - this.E2;
            int i2 = this.F2;
            in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
            Handler handler = (Handler) aVar.b;
            if (handler != null) {
                handler.post(new r(aVar, i2, j2));
            }
            this.F2 = 0;
            this.E2 = jElapsedRealtime;
        }
    }

    public final void t0() {
        this.B2 = true;
        if (this.z2) {
            return;
        }
        this.z2 = true;
        Surface surface = this.v2;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
        Handler handler = (Handler) aVar.b;
        if (handler != null) {
            handler.post(new s(SystemClock.elapsedRealtime(), aVar, surface, 0));
        }
        this.x2 = true;
    }

    public final void u0() {
        int i2 = this.M2;
        if (i2 == -1 && this.N2 == -1) {
            return;
        }
        u uVar = this.Q2;
        if (uVar != null && uVar.f19906a == i2 && uVar.b == this.N2 && uVar.f19907c == this.O2 && uVar.f19908d == this.P2) {
            return;
        }
        u uVar2 = new u(this.P2, i2, this.N2, this.O2);
        this.Q2 = uVar2;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.o2;
        Handler handler = (Handler) aVar.b;
        if (handler != null) {
            handler.post(new androidx.work.impl.utils.c(17, aVar, uVar2));
        }
    }

    public final void v0(com.google.android.exoplayer2.mediacodec.k kVar, int i2) {
        u0();
        com.google.android.exoplayer2.util.c.b("releaseOutputBuffer");
        kVar.x(i2, true);
        com.google.android.exoplayer2.util.c.m();
        this.J2 = SystemClock.elapsedRealtime() * 1000;
        this.h2.f17147e++;
        this.G2 = 0;
        t0();
    }

    @Override // com.google.android.exoplayer2.mediacodec.n, com.google.android.exoplayer2.e
    public final void w(float f2, float f3) {
        super.w(f2, f3);
        q qVar = this.n2;
        qVar.f19832i = f2;
        qVar.f19836m = 0L;
        qVar.p = -1L;
        qVar.n = -1L;
        qVar.c(false);
    }

    public final void w0(com.google.android.exoplayer2.mediacodec.k kVar, int i2, long j2) {
        u0();
        com.google.android.exoplayer2.util.c.b("releaseOutputBuffer");
        kVar.r(i2, j2);
        com.google.android.exoplayer2.util.c.m();
        this.J2 = SystemClock.elapsedRealtime() * 1000;
        this.h2.f17147e++;
        this.G2 = 0;
        t0();
    }

    public final boolean x0(com.google.android.exoplayer2.mediacodec.l lVar) {
        if (x.f19759a < 23 || this.R2 || o0(lVar.f17940a)) {
            return false;
        }
        return !lVar.f17944f || DummySurface.b(this.m2);
    }

    public final void y0(com.google.android.exoplayer2.mediacodec.k kVar, int i2) {
        com.google.android.exoplayer2.util.c.b("skipVideoBuffer");
        kVar.x(i2, false);
        com.google.android.exoplayer2.util.c.m();
        this.h2.f17148f++;
    }

    public final void z0(int i2, int i3) {
        com.google.android.exoplayer2.decoder.d dVar = this.h2;
        dVar.f17150h += i2;
        int i4 = i2 + i3;
        dVar.f17149g += i4;
        this.F2 += i4;
        int i5 = this.G2 + i4;
        this.G2 = i5;
        dVar.f17151i = Math.max(i5, dVar.f17151i);
        int i6 = this.q2;
        if (i6 <= 0 || this.F2 < i6) {
            return;
        }
        s0();
    }
}
