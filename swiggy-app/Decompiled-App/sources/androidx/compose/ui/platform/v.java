package androidx.compose.ui.platform;

import android.R;
import android.content.ClipDescription;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.Lifecycle;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes.dex */
public final class v extends androidx.core.view.accessibility.h {
    public final /* synthetic */ y b;

    public v(y yVar) {
        this.b = yVar;
    }

    @Override // androidx.core.view.accessibility.h
    public final void a(int i2, androidx.core.view.accessibility.e eVar, String str, Bundle bundle) {
        this.b.a(i2, eVar, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0214  */
    /* JADX WARN: Code duplicated, block: B:104:0x0233  */
    /* JADX WARN: Code duplicated, block: B:106:0x023c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0299 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x029f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:120:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:129:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:131:0x0302  */
    /* JADX WARN: Code duplicated, block: B:133:0x0308  */
    /* JADX WARN: Code duplicated, block: B:136:0x0314  */
    /* JADX WARN: Code duplicated, block: B:138:0x031e  */
    /* JADX WARN: Code duplicated, block: B:141:0x032c  */
    /* JADX WARN: Code duplicated, block: B:144:0x033b  */
    /* JADX WARN: Code duplicated, block: B:147:0x036c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0375  */
    /* JADX WARN: Code duplicated, block: B:152:0x0388  */
    /* JADX WARN: Code duplicated, block: B:154:0x0395  */
    /* JADX WARN: Code duplicated, block: B:158:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:161:0x03b5 A[LOOP:3: B:160:0x03b3->B:161:0x03b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:166:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:168:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:172:0x0406  */
    /* JADX WARN: Code duplicated, block: B:175:0x0415  */
    /* JADX WARN: Code duplicated, block: B:177:0x042d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0455  */
    /* JADX WARN: Code duplicated, block: B:183:0x0463  */
    /* JADX WARN: Code duplicated, block: B:185:0x046a  */
    /* JADX WARN: Code duplicated, block: B:191:0x049b  */
    /* JADX WARN: Code duplicated, block: B:193:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:195:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:201:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:203:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:206:0x0507  */
    /* JADX WARN: Code duplicated, block: B:207:0x050b  */
    /* JADX WARN: Code duplicated, block: B:210:0x0525  */
    /* JADX WARN: Code duplicated, block: B:212:0x0529  */
    /* JADX WARN: Code duplicated, block: B:213:0x052e  */
    /* JADX WARN: Code duplicated, block: B:215:0x0532  */
    /* JADX WARN: Code duplicated, block: B:218:0x0540  */
    /* JADX WARN: Code duplicated, block: B:220:0x0546  */
    /* JADX WARN: Code duplicated, block: B:221:0x054a  */
    /* JADX WARN: Code duplicated, block: B:223:0x0551  */
    /* JADX WARN: Code duplicated, block: B:225:0x0559  */
    /* JADX WARN: Code duplicated, block: B:228:0x0560  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:230:0x056a  */
    /* JADX WARN: Code duplicated, block: B:232:0x0574  */
    /* JADX WARN: Code duplicated, block: B:233:0x057b  */
    /* JADX WARN: Code duplicated, block: B:237:0x058a  */
    /* JADX WARN: Code duplicated, block: B:239:0x058d  */
    /* JADX WARN: Code duplicated, block: B:242:0x05a4 A[LOOP:7: B:238:0x058b->B:242:0x05a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:245:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:248:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:24:0x0081  */
    /* JADX WARN: Code duplicated, block: B:251:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:254:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:256:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:257:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:260:0x0606  */
    /* JADX WARN: Code duplicated, block: B:261:0x060b  */
    /* JADX WARN: Code duplicated, block: B:264:0x0625  */
    /* JADX WARN: Code duplicated, block: B:266:0x0638  */
    /* JADX WARN: Code duplicated, block: B:268:0x0642  */
    /* JADX WARN: Code duplicated, block: B:269:0x064a  */
    /* JADX WARN: Code duplicated, block: B:272:0x065c  */
    /* JADX WARN: Code duplicated, block: B:273:0x0664  */
    /* JADX WARN: Code duplicated, block: B:276:0x066f  */
    /* JADX WARN: Code duplicated, block: B:279:0x067d  */
    /* JADX WARN: Code duplicated, block: B:281:0x0681  */
    /* JADX WARN: Code duplicated, block: B:282:0x0683  */
    /* JADX WARN: Code duplicated, block: B:284:0x0686  */
    /* JADX WARN: Code duplicated, block: B:285:0x0688  */
    /* JADX WARN: Code duplicated, block: B:287:0x068b  */
    /* JADX WARN: Code duplicated, block: B:288:0x068d  */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:293:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:295:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:296:0x06af  */
    /* JADX WARN: Code duplicated, block: B:300:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:301:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:302:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:307:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:308:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:310:0x06c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:314:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:317:0x06da  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:322:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:324:0x0704  */
    /* JADX WARN: Code duplicated, block: B:327:0x071a  */
    /* JADX WARN: Code duplicated, block: B:330:0x072c  */
    /* JADX WARN: Code duplicated, block: B:332:0x0736  */
    /* JADX WARN: Code duplicated, block: B:335:0x074c  */
    /* JADX WARN: Code duplicated, block: B:338:0x0763  */
    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:341:0x0779  */
    /* JADX WARN: Code duplicated, block: B:345:0x078d  */
    /* JADX WARN: Code duplicated, block: B:346:0x0795  */
    /* JADX WARN: Code duplicated, block: B:348:0x0798  */
    /* JADX WARN: Code duplicated, block: B:351:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:355:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:357:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:359:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:360:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:363:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:367:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:369:0x0802  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:373:0x0812  */
    /* JADX WARN: Code duplicated, block: B:376:0x081d  */
    /* JADX WARN: Code duplicated, block: B:378:0x0827  */
    /* JADX WARN: Code duplicated, block: B:380:0x082d  */
    /* JADX WARN: Code duplicated, block: B:381:0x0836  */
    /* JADX WARN: Code duplicated, block: B:383:0x0839  */
    /* JADX WARN: Code duplicated, block: B:386:0x083e  */
    /* JADX WARN: Code duplicated, block: B:389:0x084d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:391:0x085d  */
    /* JADX WARN: Code duplicated, block: B:395:0x0866  */
    /* JADX WARN: Code duplicated, block: B:397:0x0869  */
    /* JADX WARN: Code duplicated, block: B:402:0x087e  */
    /* JADX WARN: Code duplicated, block: B:405:0x088b  */
    /* JADX WARN: Code duplicated, block: B:409:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:411:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:412:0x08be  */
    /* JADX WARN: Code duplicated, block: B:415:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:418:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:422:0x0907  */
    /* JADX WARN: Code duplicated, block: B:425:0x090c  */
    /* JADX WARN: Code duplicated, block: B:428:0x0929  */
    /* JADX WARN: Code duplicated, block: B:431:0x092e  */
    /* JADX WARN: Code duplicated, block: B:434:0x0939  */
    /* JADX WARN: Code duplicated, block: B:439:0x095e  */
    /* JADX WARN: Code duplicated, block: B:440:0x096b  */
    /* JADX WARN: Code duplicated, block: B:442:0x097c  */
    /* JADX WARN: Code duplicated, block: B:444:0x098b  */
    /* JADX WARN: Code duplicated, block: B:446:0x099f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:450:0x09ab  */
    /* JADX WARN: Code duplicated, block: B:452:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:453:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:455:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:457:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:461:0x09de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:464:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:468:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:470:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:473:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:476:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:478:0x0a23  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:480:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:481:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:483:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:484:0x0a38  */
    /* JADX WARN: Code duplicated, block: B:488:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:490:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:491:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:493:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:494:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:498:0x0a67 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:519:0x0ac7  */
    /* JADX WARN: Code duplicated, block: B:522:0x0ace  */
    /* JADX WARN: Code duplicated, block: B:524:0x0ade A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:531:0x0af2  */
    /* JADX WARN: Code duplicated, block: B:534:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:537:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:540:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:543:0x0b55  */
    /* JADX WARN: Code duplicated, block: B:545:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:548:0x0b75  */
    /* JADX WARN: Code duplicated, block: B:551:0x0b8b  */
    /* JADX WARN: Code duplicated, block: B:554:0x0b9f  */
    /* JADX WARN: Code duplicated, block: B:556:0x0baf  */
    /* JADX WARN: Code duplicated, block: B:558:0x0bbf  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:561:0x0bcc  */
    /* JADX WARN: Code duplicated, block: B:562:0x0bce  */
    /* JADX WARN: Code duplicated, block: B:564:0x0bd1  */
    /* JADX WARN: Code duplicated, block: B:566:0x0be2 A[LOOP:8: B:565:0x0be0->B:566:0x0be2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:569:0x0bfa  */
    /* JADX WARN: Code duplicated, block: B:571:0x0c0d  */
    /* JADX WARN: Code duplicated, block: B:572:0x0c10  */
    /* JADX WARN: Code duplicated, block: B:574:0x0c14  */
    /* JADX WARN: Code duplicated, block: B:575:0x0c2c  */
    /* JADX WARN: Code duplicated, block: B:579:0x0c3f A[LOOP:10: B:578:0x0c3d->B:579:0x0c3f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0129  */
    /* JADX WARN: Code duplicated, block: B:580:0x0c5c  */
    /* JADX WARN: Code duplicated, block: B:582:0x0c66 A[LOOP:11: B:581:0x0c64->B:582:0x0c66, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:584:0x0c8e  */
    /* JADX WARN: Code duplicated, block: B:588:0x0cb1  */
    /* JADX WARN: Code duplicated, block: B:58:0x0133  */
    /* JADX WARN: Code duplicated, block: B:590:0x0cbb  */
    /* JADX WARN: Code duplicated, block: B:591:0x0cc1  */
    /* JADX WARN: Code duplicated, block: B:593:0x0cce  */
    /* JADX WARN: Code duplicated, block: B:596:0x0cdb  */
    /* JADX WARN: Code duplicated, block: B:601:0x0cf9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0136  */
    /* JADX WARN: Code duplicated, block: B:612:0x0d0e  */
    /* JADX WARN: Code duplicated, block: B:614:0x01f7 A[EDGE_INSN: B:614:0x01f7->B:96:0x01f7 BREAK  A[LOOP:0: B:76:0x018a->B:95:0x01f0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0140  */
    /* JADX WARN: Code duplicated, block: B:620:0x0347 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x03a3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x0403 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x0599 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x05a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x09a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0153  */
    /* JADX WARN: Code duplicated, block: B:68:0x0157  */
    /* JADX WARN: Code duplicated, block: B:72:0x0171  */
    /* JADX WARN: Code duplicated, block: B:74:0x0177  */
    /* JADX WARN: Code duplicated, block: B:78:0x018e  */
    /* JADX WARN: Code duplicated, block: B:7:0x002c  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01be  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:99:0x0205  */
    /* JADX WARN: Instruction removed from duplicated block: B:612:0x0d0e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r4v13, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v15, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.util.ArrayList] */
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
    @Override // androidx.core.view.accessibility.h
    public final androidx.core.view.accessibility.e b(int i2) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain;
        androidx.core.view.accessibility.e eVar;
        int i3;
        androidx.compose.ui.semantics.t tVarL;
        Integer numValueOf;
        int iIntValue;
        androidx.collection.a0 a0Var;
        androidx.collection.z zVar;
        androidx.collection.a1 a1Var;
        Resources resources;
        androidx.compose.ui.semantics.n nVar;
        androidx.collection.p0 p0Var;
        androidx.compose.ui.semantics.k kVar;
        AccessibilityManager accessibilityManager;
        androidx.collection.a1 a1Var2;
        boolean zA;
        List listJ;
        int size;
        boolean z;
        int i4;
        int i5;
        AccessibilityNodeInfo accessibilityNodeInfo;
        androidx.compose.ui.text.h hVarG;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        androidx.compose.ui.semantics.t tVar;
        androidx.compose.ui.semantics.k kVar2;
        androidx.collection.p0 p0Var2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        Resources resources2;
        SpannableString spannableString;
        androidx.compose.ui.semantics.a0 a0Var2;
        androidx.collection.p0 p0Var3;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        androidx.compose.ui.semantics.t tVar2;
        String strF;
        ToggleableState toggleableState;
        Boolean bool;
        androidx.compose.ui.semantics.k kVar3;
        int i6;
        List list;
        String str;
        String str2;
        int i7;
        Boolean bool2;
        Integer num;
        int iIntValue2;
        androidx.compose.ui.semantics.a0 a0Var3;
        y yVar;
        int i8;
        boolean z2;
        androidx.compose.ui.semantics.t tVarL2;
        androidx.compose.ui.semantics.h hVar;
        androidx.compose.ui.semantics.a aVar;
        androidx.compose.ui.semantics.a aVar2;
        androidx.compose.ui.semantics.a aVar3;
        String strK;
        boolean z3;
        androidx.compose.ui.semantics.j jVar;
        androidx.compose.ui.semantics.d dVar;
        ArrayList arrayList;
        boolean zH;
        int size2;
        int size3;
        List listJ2;
        int size4;
        int i9;
        androidx.compose.ui.semantics.t tVar3;
        androidx.compose.ui.semantics.l lVar;
        androidx.compose.ui.semantics.l lVar2;
        boolean z4;
        int iD;
        Bundle bundle;
        u uVar;
        int iD2;
        String str3;
        androidx.core.view.accessibility.e eVar2;
        androidx.compose.ui.viewinterop.c cVarV;
        androidx.compose.ui.viewinterop.c cVarV2;
        androidx.compose.ui.semantics.a aVar4;
        androidx.compose.ui.semantics.a aVar5;
        androidx.compose.ui.semantics.a aVar6;
        androidx.compose.ui.semantics.a0 a0Var4;
        List list2;
        androidx.collection.a1 a1Var3;
        int i10;
        androidx.collection.h0 h0VarA;
        androidx.collection.a1 a1Var4;
        boolean z5;
        int size5;
        int i11;
        androidx.collection.h0 h0Var;
        androidx.collection.a0 a0Var5;
        int[] iArr;
        int i12;
        ArrayList arrayList2;
        int size6;
        int i13;
        int size7;
        int i14;
        androidx.compose.ui.semantics.f fVar;
        String str4;
        boolean z6;
        androidx.compose.ui.semantics.n nVar2;
        androidx.compose.ui.semantics.a aVar7;
        androidx.compose.ui.semantics.a aVar8;
        androidx.compose.ui.semantics.a aVar9;
        androidx.compose.ui.semantics.a aVar10;
        boolean z7;
        boolean z8;
        androidx.core.view.accessibility.b bVar;
        boolean z9;
        androidx.core.view.accessibility.b bVar2;
        androidx.compose.ui.semantics.a aVar11;
        float f2;
        kotlin.ranges.f fVar2;
        androidx.compose.ui.semantics.a0 a0Var6;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        ArrayList arrayList3;
        CharSequence charSequenceH;
        boolean z10;
        androidx.compose.ui.semantics.a aVar12;
        String str5;
        List list3;
        boolean z11;
        androidx.compose.ui.node.f0 f0VarD;
        androidx.compose.ui.semantics.n nVarX;
        boolean zE;
        boolean z12;
        androidx.compose.ui.semantics.a aVar13;
        androidx.compose.ui.semantics.a aVar14;
        androidx.compose.ui.semantics.a aVar15;
        androidx.compose.ui.semantics.a aVar16;
        ClipDescription primaryClipDescription;
        boolean zHasMimeType;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        int i15;
        boolean z17;
        boolean z18;
        int iD3;
        androidx.compose.ui.semantics.t tVarL3;
        boolean zBooleanValue;
        androidx.compose.ui.semantics.n nVar3;
        androidx.compose.ui.semantics.a0 a0Var7;
        boolean zBooleanValue2;
        androidx.compose.ui.text.font.h fontFamilyResolver;
        androidx.compose.ui.unit.d density;
        com.facebook.applinks.c cVar;
        SpannableString spannableString2;
        List list4;
        ArrayList arrayList4;
        SpannableString spannableString3;
        ?? arrayList5;
        int size8;
        int i16;
        ?? arrayList6;
        int size9;
        int i17;
        List listA;
        int size10;
        int i18;
        androidx.compose.ui.text.f fVar3;
        int i19;
        Object obj;
        int i20;
        androidx.compose.ui.text.v vVar;
        WeakHashMap weakHashMap;
        Object gVar;
        androidx.compose.ui.text.d1 d1Var;
        WeakHashMap weakHashMap2;
        Object uRLSpan;
        int size11;
        int i21;
        androidx.compose.ui.text.f fVar4;
        int size12;
        int i22;
        androidx.compose.ui.text.f fVar5;
        int size13;
        int i23;
        int i24;
        int i25;
        androidx.compose.ui.text.s0 s0VarA;
        androidx.compose.ui.text.style.o oVar;
        androidx.compose.ui.text.style.k kVar4;
        androidx.compose.ui.text.font.i iVar;
        androidx.compose.ui.text.font.p pVar;
        SpannableString spannableString4;
        androidx.compose.ui.text.font.t tVar4;
        int i26;
        int i27;
        androidx.compose.ui.text.intl.b bVar3;
        long j2;
        int i28;
        androidx.compose.ui.text.font.q qVar;
        int i29;
        androidx.compose.ui.semantics.t tVar5;
        androidx.collection.p pVarJ;
        int i30;
        androidx.compose.ui.viewinterop.c cVar2;
        androidx.compose.ui.semantics.u uVar2;
        boolean zE2;
        androidx.compose.ui.semantics.t tVar6;
        int i31;
        int i32;
        String strH0;
        Object parentForAccessibility;
        View view;
        y yVar2 = this.b;
        AccessibilityManager accessibilityManager2 = yVar2.f8163d;
        u uVar3 = yVar2.f8161a;
        if (uVar3.getComposeViewContext().f8042c.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            if (accessibilityManager2.isEnabled()) {
                eVar2 = null;
            } else {
                eVar2 = new androidx.core.view.accessibility.e(AccessibilityNodeInfo.obtain());
            }
            yVar = yVar2;
            i7 = i2;
        } else {
            androidx.compose.ui.semantics.u uVar4 = (androidx.compose.ui.semantics.u) yVar2.j().b(i2);
            if (uVar4 == null) {
                if (accessibilityManager2.isEnabled()) {
                    eVar2 = null;
                } else {
                    eVar2 = new androidx.core.view.accessibility.e(AccessibilityNodeInfo.obtain());
                }
                yVar = yVar2;
                i7 = i2;
            } else {
                androidx.compose.ui.semantics.t tVar7 = uVar4.f8251a;
                boolean zE3 = Intrinsics.e(androidx.compose.ui.semantics.o.e(tVar7.k(), androidx.compose.ui.semantics.w.o), Boolean.TRUE);
                if (!zE3) {
                    accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    eVar = new androidx.core.view.accessibility.e(accessibilityNodeInfoObtain);
                    i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        androidx.core.view.accessibility.c.f(accessibilityNodeInfoObtain, zE3);
                    } else {
                        eVar.l(64, zE3);
                    }
                    if (i2 == -1) {
                        parentForAccessibility = uVar3.getParentForAccessibility();
                        if (parentForAccessibility instanceof View) {
                            view = (View) parentForAccessibility;
                        } else {
                            view = null;
                        }
                        eVar.b = -1;
                        accessibilityNodeInfoObtain.setParent(view);
                    } else {
                        tVarL = tVar7.l();
                        if (tVarL != null) {
                            numValueOf = Integer.valueOf(tVarL.f8250f);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            androidx.compose.ui.internal.a.d("semanticsNode " + i2 + " has null parent");
                            androidx.work.impl.model.p.e();
                            return null;
                        }
                        iIntValue = numValueOf.intValue();
                        if (iIntValue == uVar3.getSemanticsOwner().a().f8250f) {
                            iIntValue = -1;
                        }
                        eVar.b = iIntValue;
                        accessibilityNodeInfoObtain.setParent(uVar3, iIntValue);
                    }
                    eVar.f9884c = i2;
                    accessibilityNodeInfoObtain.setSource(uVar3, i2);
                    accessibilityNodeInfoObtain.setBoundsInScreen(yVar2.b(uVar4));
                    a0Var = y.K;
                    zVar = yVar2.G;
                    a1Var = yVar2.p;
                    resources = uVar3.getContext().getResources();
                    eVar.n("android.view.View");
                    nVar = tVar7.f8248d;
                    p0Var = nVar.f8241a;
                    if (p0Var.c(androidx.compose.ui.semantics.w.G)) {
                        eVar.n("android.widget.EditText");
                    }
                    if (p0Var.c(androidx.compose.ui.semantics.w.C)) {
                        eVar.n("android.widget.TextView");
                    }
                    kVar = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.z);
                    if (kVar != null) {
                        i31 = kVar.f8227a;
                        if (tVar7.o()) {
                            accessibilityManager = accessibilityManager2;
                            i32 = 4;
                            if (androidx.compose.ui.semantics.t.j(4, tVar7).isEmpty()) {
                            }
                            accessibilityNodeInfoObtain.setPackageName(uVar3.getContext().getPackageName());
                            accessibilityNodeInfoObtain.setImportantForAccessibility(androidx.compose.ui.semantics.o.g(tVar7));
                            if (i3 >= 34) {
                                zA = androidx.compose.foundation.text.input.internal.k.a(accessibilityManager);
                            } else {
                                zA = true;
                            }
                            listJ = androidx.compose.ui.semantics.t.j(4, tVar7);
                            size = listJ.size();
                            z = zA;
                            i4 = 0;
                            i5 = 0;
                            while (true) {
                                accessibilityNodeInfo = eVar.f9883a;
                                if (i5 < size) {
                                    break;
                                }
                                int i33 = size;
                                tVar5 = (androidx.compose.ui.semantics.t) listJ.get(i5);
                                List list5 = listJ;
                                pVarJ = yVar2.j();
                                int i34 = i5;
                                i30 = tVar5.f8250f;
                                if (pVarJ.a(i30)) {
                                    cVar2 = uVar3.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(tVar5.f8247c);
                                    if (i30 != -1) {
                                        if (cVar2 != null) {
                                            accessibilityNodeInfoObtain.addChild(cVar2);
                                        } else {
                                            uVar2 = (androidx.compose.ui.semantics.u) yVar2.j().b(i30);
                                            if (uVar2 != null || (tVar6 = uVar2.f8251a) == null) {
                                                zE2 = false;
                                            } else {
                                                zE2 = Intrinsics.e(androidx.compose.ui.semantics.o.e(tVar6.k(), androidx.compose.ui.semantics.w.o), Boolean.TRUE);
                                            }
                                            if (z || !zE2) {
                                                accessibilityNodeInfo.addChild(uVar3, i30);
                                            }
                                        }
                                        zVar.f(i30, i4);
                                        i4++;
                                    }
                                }
                                i5 = i34 + 1;
                                listJ = list5;
                                size = i33;
                            }
                            if (i2 == yVar2.f8167h) {
                                accessibilityNodeInfo.setAccessibilityFocused(true);
                                eVar.b(androidx.core.view.accessibility.b.f9872h);
                            } else {
                                accessibilityNodeInfo.setAccessibilityFocused(false);
                                eVar.b(androidx.core.view.accessibility.b.f9871g);
                            }
                            hVarG = m1.g(tVar7);
                            if (hVarG != null) {
                                fontFamilyResolver = uVar3.getFontFamilyResolver();
                                density = uVar3.getDensity();
                                cVar = yVar2.C;
                                String str6 = hVarG.b;
                                list4 = hVarG.f8469a;
                                spannableString2 = new SpannableString(str6);
                                arrayList4 = hVarG.f8470c;
                                if (arrayList4 != null) {
                                    size13 = arrayList4.size();
                                    i23 = 0;
                                    while (i23 < size13) {
                                        int i35 = size13;
                                        androidx.compose.ui.text.f fVar6 = (androidx.compose.ui.text.f) arrayList4.get(i23);
                                        ArrayList arrayList7 = arrayList4;
                                        androidx.compose.ui.text.s0 s0Var = (androidx.compose.ui.text.s0) fVar6.f8400a;
                                        i24 = fVar6.b;
                                        i25 = fVar6.f8401c;
                                        int i36 = i23;
                                        s0VarA = androidx.compose.ui.text.s0.a(s0Var, 0L, 0L, null, null, 0L, null, 65503);
                                        androidx.compose.ui.text.style.n nVar4 = s0VarA.f8633a;
                                        oVar = s0VarA.f8641j;
                                        androidx.compose.ui.semantics.k kVar5 = kVar;
                                        kVar4 = s0VarA.f8644m;
                                        androidx.compose.ui.semantics.t tVar8 = tVar7;
                                        iVar = s0VarA.f8637f;
                                        Resources resources3 = resources;
                                        pVar = s0VarA.f8635d;
                                        androidx.collection.p0 p0Var4 = p0Var;
                                        AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfoObtain;
                                        kotlin.jvm.internal.u.b0(spannableString2, nVar4.b(), i24, i25);
                                        spannableString4 = spannableString2;
                                        kotlin.jvm.internal.u.c0(spannableString4, s0VarA.b, density, i24, i25);
                                        tVar4 = s0VarA.f8634c;
                                        if (tVar4 == null || pVar != null) {
                                            if (tVar4 == null) {
                                                tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                            }
                                            if (pVar != null) {
                                                i26 = pVar.f8446a;
                                            } else {
                                                i26 = 0;
                                            }
                                            StyleSpan styleSpan = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                            i27 = 33;
                                            spannableString4.setSpan(styleSpan, i24, i25, 33);
                                        } else {
                                            i27 = 33;
                                        }
                                        if (iVar == null) {
                                            if (iVar instanceof androidx.compose.ui.text.font.v) {
                                                spannableString4.setSpan(new TypefaceSpan(((androidx.compose.ui.text.font.v) iVar).f8462f), i24, i25, i27);
                                            } else if (Build.VERSION.SDK_INT >= 28) {
                                                qVar = s0VarA.f8636e;
                                                if (qVar != null) {
                                                    i29 = qVar.f8447a;
                                                } else {
                                                    i29 = Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
                                                }
                                                Object value = ((androidx.compose.ui.text.font.k) fontFamilyResolver).b(iVar, androidx.compose.ui.text.font.t.f8453g, 0, i29).getValue();
                                                value.getClass();
                                                i27 = 33;
                                                spannableString4.setSpan(androidx.compose.foundation.text.contextmenu.internal.z.r((Typeface) value), i24, i25, 33);
                                            } else {
                                                i27 = 33;
                                            }
                                        }
                                        if (kVar4 != null) {
                                            i28 = kVar4.f8662a;
                                            if ((i28 | 1) == i28) {
                                                spannableString4.setSpan(new UnderlineSpan(), i24, i25, i27);
                                            }
                                            if ((i28 | 2) == i28) {
                                                spannableString4.setSpan(new StrikethroughSpan(), i24, i25, i27);
                                            }
                                        }
                                        if (oVar != null) {
                                            spannableString4.setSpan(new ScaleXSpan(oVar.f8666a), i24, i25, i27);
                                        }
                                        bVar3 = s0VarA.f8642k;
                                        if (bVar3 != null) {
                                            spannableString4.setSpan(coil3.network.g.H(bVar3), i24, i25, i27);
                                        }
                                        j2 = s0VarA.f8643l;
                                        if (j2 != 16) {
                                            spannableString4.setSpan(new BackgroundColorSpan(androidx.compose.ui.graphics.i0.o(j2)), i24, i25, i27);
                                        }
                                        i23 = i36 + 1;
                                        spannableString2 = spannableString4;
                                        accessibilityNodeInfo = accessibilityNodeInfo;
                                        size13 = i35;
                                        arrayList4 = arrayList7;
                                        kVar = kVar5;
                                        tVar7 = tVar8;
                                        resources = resources3;
                                        accessibilityNodeInfoObtain = accessibilityNodeInfo6;
                                        p0Var = p0Var4;
                                    }
                                }
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                tVar = tVar7;
                                kVar2 = kVar;
                                p0Var2 = p0Var;
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                                spannableString3 = spannableString2;
                                resources2 = resources;
                                int length = str6.length();
                                if (list4 != null) {
                                    arrayList5 = new ArrayList(list4.size());
                                    size12 = list4.size();
                                    while (i22 < size12) {
                                        Object obj2 = list4.get(i22);
                                        fVar5 = (androidx.compose.ui.text.f) obj2;
                                        if (!(fVar5.f8400a instanceof androidx.compose.ui.text.e1) && androidx.compose.ui.text.i.c(0, length, fVar5.b, fVar5.f8401c)) {
                                            arrayList5.add(obj2);
                                        }
                                    }
                                } else {
                                    arrayList5 = EmptyList.f87280a;
                                }
                                arrayList5.getClass();
                                size8 = ((Collection) arrayList5).size();
                                while (i16 < size8) {
                                    androidx.compose.ui.text.f fVar7 = (androidx.compose.ui.text.f) arrayList5.get(i16);
                                    spannableString3.setSpan(coil3.svg.internal.a.V((androidx.compose.ui.text.e1) fVar7.f8400a), fVar7.b, fVar7.f8401c, 33);
                                }
                                int length2 = str6.length();
                                if (list4 != null) {
                                    arrayList6 = new ArrayList(list4.size());
                                    size11 = list4.size();
                                    while (i21 < size11) {
                                        Object obj3 = list4.get(i21);
                                        fVar4 = (androidx.compose.ui.text.f) obj3;
                                        if (!(fVar4.f8400a instanceof androidx.compose.ui.text.d1) && androidx.compose.ui.text.i.c(0, length2, fVar4.b, fVar4.f8401c)) {
                                            arrayList6.add(obj3);
                                        }
                                    }
                                } else {
                                    arrayList6 = EmptyList.f87280a;
                                }
                                arrayList6.getClass();
                                size9 = ((Collection) arrayList6).size();
                                while (i17 < size9) {
                                    androidx.compose.ui.text.f fVar8 = (androidx.compose.ui.text.f) arrayList6.get(i17);
                                    d1Var = (androidx.compose.ui.text.d1) fVar8.f8400a;
                                    int i37 = fVar8.b;
                                    int i38 = fVar8.f8401c;
                                    weakHashMap2 = (WeakHashMap) cVar.b;
                                    uRLSpan = weakHashMap2.get(d1Var);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(d1Var.a());
                                        weakHashMap2.put(d1Var, uRLSpan);
                                    }
                                    spannableString3.setSpan((URLSpan) uRLSpan, i37, i38, 33);
                                }
                                listA = hVarG.a(str6.length());
                                size10 = listA.size();
                                while (i18 < size10) {
                                    fVar3 = (androidx.compose.ui.text.f) listA.get(i18);
                                    i19 = fVar3.b;
                                    obj = fVar3.f8400a;
                                    i20 = fVar3.f8401c;
                                    if (i19 != i20) {
                                        vVar = (androidx.compose.ui.text.v) obj;
                                        if ((vVar instanceof androidx.compose.ui.text.u) || ((androidx.compose.ui.text.u) vVar).a() != null) {
                                            weakHashMap = (WeakHashMap) cVar.f16242d;
                                            gVar = weakHashMap.get(fVar3);
                                            if (gVar == null) {
                                                gVar = new androidx.compose.ui.text.platform.g(vVar);
                                                weakHashMap.put(fVar3, gVar);
                                            }
                                            spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                        } else {
                                            obj.getClass();
                                            androidx.compose.ui.text.u uVar5 = (androidx.compose.ui.text.u) obj;
                                            androidx.compose.ui.text.f fVar9 = new androidx.compose.ui.text.f(uVar5, i19, i20);
                                            WeakHashMap weakHashMap3 = (WeakHashMap) cVar.f16241c;
                                            Object uRLSpan2 = weakHashMap3.get(fVar9);
                                            if (uRLSpan2 == null) {
                                                uRLSpan2 = new URLSpan(uVar5.d());
                                                weakHashMap3.put(fVar9, uRLSpan2);
                                            }
                                            spannableString3.setSpan((URLSpan) uRLSpan2, i19, i20, 33);
                                        }
                                    }
                                }
                                spannableString = (SpannableString) y.G(spannableString3);
                            } else {
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                tVar = tVar7;
                                kVar2 = kVar;
                                p0Var2 = p0Var;
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                                zVar = zVar;
                                resources2 = resources;
                                spannableString = null;
                            }
                            eVar.B(spannableString);
                            a0Var2 = androidx.compose.ui.semantics.w.M;
                            p0Var3 = p0Var2;
                            if (p0Var3.c(a0Var2)) {
                                accessibilityNodeInfo5 = accessibilityNodeInfo3;
                                accessibilityNodeInfo5.setContentInvalid(true);
                                accessibilityNodeInfo4 = accessibilityNodeInfo2;
                                accessibilityNodeInfo4.setError((CharSequence) androidx.compose.ui.semantics.o.e(nVar, a0Var2));
                            } else {
                                accessibilityNodeInfo4 = accessibilityNodeInfo2;
                                accessibilityNodeInfo5 = accessibilityNodeInfo3;
                            }
                            tVar2 = tVar;
                            Resources resources4 = resources2;
                            strF = m1.f(tVar2, resources4);
                            if (Build.VERSION.SDK_INT >= 30) {
                                androidx.core.view.i.c(accessibilityNodeInfo4, strF);
                            } else {
                                accessibilityNodeInfo4.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strF);
                            }
                            eVar.m(m1.e(tVar2));
                            toggleableState = (ToggleableState) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.K);
                            if (toggleableState != null) {
                                if (toggleableState == ToggleableState.On) {
                                    accessibilityNodeInfo4.setChecked(true);
                                } else if (toggleableState == ToggleableState.Off) {
                                    accessibilityNodeInfo4.setChecked(false);
                                }
                            }
                            bool = (Boolean) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J);
                            if (bool != null) {
                                zBooleanValue2 = bool.booleanValue();
                                if (kVar2 == null) {
                                    kVar3 = kVar2;
                                    i6 = 4;
                                } else {
                                    kVar3 = kVar2;
                                    i6 = 4;
                                    if (kVar3.f8227a == 4) {
                                        eVar.z(zBooleanValue2);
                                    }
                                }
                                accessibilityNodeInfo4.setChecked(zBooleanValue2);
                            } else {
                                kVar3 = kVar2;
                                i6 = 4;
                            }
                            if (nVar.f8242c || androidx.compose.ui.semantics.t.j(i6, tVar2).isEmpty()) {
                                list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list != null) {
                                    str = (String) CollectionsKt.firstOrNull(list);
                                } else {
                                    str = null;
                                }
                                eVar.r(str);
                            }
                            str2 = (String) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.A);
                            if (str2 != null) {
                                tVarL3 = tVar2;
                                while (true) {
                                    if (tVarL3 != null) {
                                        zBooleanValue = false;
                                        break;
                                    }
                                    nVar3 = tVarL3.f8248d;
                                    a0Var7 = androidx.compose.ui.semantics.x.f8267a;
                                    if (nVar3.f8241a.c(a0Var7)) {
                                        zBooleanValue = ((Boolean) nVar3.c(a0Var7)).booleanValue();
                                        break;
                                    }
                                    tVarL3 = tVarL3.l();
                                }
                                if (zBooleanValue) {
                                    accessibilityNodeInfo5.setViewIdResourceName(str2);
                                }
                            }
                            if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8261h)) != null) {
                                eVar.t(true);
                            }
                            if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8262i)) != null) {
                                eVar.C();
                            }
                            i7 = i2;
                            if (i7 != -1) {
                                iD3 = zVar.d(tVar2.f8250f);
                                if (iD3 != -1) {
                                    accessibilityNodeInfo5.setDrawingOrder(iD3);
                                } else {
                                    Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                                }
                            }
                            accessibilityNodeInfo5.setPassword(p0Var3.c(androidx.compose.ui.semantics.w.L));
                            Object objE = androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.O);
                            bool2 = Boolean.TRUE;
                            accessibilityNodeInfo5.setEditable(Intrinsics.e(objE, bool2));
                            num = (Integer) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.P);
                            if (num != null) {
                                iIntValue2 = num.intValue();
                            } else {
                                iIntValue2 = -1;
                            }
                            accessibilityNodeInfo4.setMaxTextLength(iIntValue2);
                            eVar.s(m1.a(tVar2));
                            a0Var3 = androidx.compose.ui.semantics.w.f8265l;
                            accessibilityNodeInfo4.setFocusable(p0Var3.c(a0Var3));
                            if (accessibilityNodeInfo5.isFocusable()) {
                                accessibilityNodeInfo4.setFocused(((Boolean) nVar.c(a0Var3)).booleanValue());
                                if (accessibilityNodeInfo5.isFocused()) {
                                    i8 = 2;
                                    eVar.a(2);
                                    yVar = yVar2;
                                    yVar.f8168i = i7;
                                } else {
                                    yVar = yVar2;
                                    i8 = 2;
                                    z2 = true;
                                    eVar.a(1);
                                }
                                accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                                if (tVar2.o()) {
                                    tVarL2 = tVar2.l();
                                    tVarL2.getClass();
                                } else {
                                    tVarL2 = tVar2;
                                }
                                if (tVarL2.n().f()) {
                                    accessibilityNodeInfo4.setVisibleToUser(false);
                                }
                                hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                                if (hVar != null) {
                                    i15 = hVar.f8221a;
                                    if (i15 == 0) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    if (z17) {
                                        if (i15 == 1) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        if (!z18) {
                                            i8 = 1;
                                        }
                                    } else {
                                        i8 = 1;
                                    }
                                    accessibilityNodeInfo5.setLiveRegion(i8);
                                }
                                eVar.o(false);
                                aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                                if (aVar != null) {
                                    boolean zE4 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                                    if (kVar3 == null && kVar3.f8227a == 4) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        z14 = true;
                                    } else {
                                        if (kVar3 == null && kVar3.f8227a == 3) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        if (z16) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                    }
                                    if (z14 || (z14 && !zE4)) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    eVar.o(z15);
                                    if (m1.a(tVar2) && accessibilityNodeInfo5.isClickable()) {
                                        eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                                    }
                                }
                                accessibilityNodeInfo4.setLongClickable(false);
                                aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                                if (aVar2 != null) {
                                    accessibilityNodeInfo4.setLongClickable(true);
                                    if (m1.a(tVar2)) {
                                        eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                                    }
                                }
                                aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                                if (aVar3 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                                }
                                if (m1.a(tVar2)) {
                                    aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                                    if (aVar13 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                                    }
                                    aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                                    if (aVar14 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                                    }
                                    aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                                    if (aVar15 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                                    }
                                    aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                                    if (aVar16 != null && accessibilityNodeInfo5.isFocused()) {
                                        primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                                        if (primaryClipDescription != null) {
                                            zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                        } else {
                                            zHasMimeType = false;
                                        }
                                        if (zHasMimeType) {
                                            eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                                        }
                                    }
                                }
                                strK = y.k(tVar2);
                                if (strK != null || strK.length() == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (!z3) {
                                    accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                                    aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                                    if (aVar12 != null) {
                                        str5 = aVar12.f8214a;
                                    } else {
                                        str5 = null;
                                    }
                                    eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                                    eVar.a(256);
                                    eVar.a(512);
                                    accessibilityNodeInfo4.setMovementGranularities(11);
                                    list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                    if (list3 != null || list3.isEmpty()) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11 && p0Var3.c(androidx.compose.ui.semantics.m.f8229a)) {
                                        if (p0Var3.c(androidx.compose.ui.semantics.w.G) || Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, a0Var3), bool2)) {
                                            f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                            if (f0VarD != null) {
                                                nVarX = f0VarD.x();
                                                if (nVarX != null) {
                                                    zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                                } else {
                                                    zE = false;
                                                }
                                                z12 = zE ? false : true;
                                            }
                                        }
                                        if (!z12) {
                                            accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                        }
                                    }
                                }
                                if (Build.VERSION.SDK_INT >= 26) {
                                    arrayList3 = new ArrayList();
                                    arrayList3.add("androidx.compose.ui.semantics.id");
                                    charSequenceH = eVar.h();
                                    if (charSequenceH != null || charSequenceH.length() == 0) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (!z10 && p0Var3.c(androidx.compose.ui.semantics.m.f8229a)) {
                                        arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                    }
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                                        arrayList3.add("androidx.compose.ui.semantics.testTag");
                                    }
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                                        arrayList3.add("androidx.compose.ui.semantics.shapeType");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                                    }
                                    eVar.k(arrayList3);
                                }
                                jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                                if (jVar != null) {
                                    f2 = jVar.f8226a;
                                    fVar2 = jVar.b;
                                    a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                                    if (p0Var3.c(a0Var6)) {
                                        eVar.n("android.widget.SeekBar");
                                    } else {
                                        eVar.n("android.widget.ProgressBar");
                                    }
                                    if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                                        accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                                    }
                                    if (p0Var3.c(a0Var6) && m1.a(tVar2)) {
                                        fFloatValue = ((Number) fVar2.a()).floatValue();
                                        fFloatValue2 = ((Number) fVar2.b()).floatValue();
                                        if (fFloatValue < fFloatValue2) {
                                            fFloatValue = fFloatValue2;
                                        }
                                        if (f2 < fFloatValue) {
                                            eVar.b(androidx.core.view.accessibility.b.f9873i);
                                        }
                                        fFloatValue3 = ((Number) fVar2.b()).floatValue();
                                        fFloatValue4 = ((Number) fVar2.a()).floatValue();
                                        if (fFloatValue3 > fFloatValue4) {
                                            fFloatValue3 = fFloatValue4;
                                        }
                                        if (f2 > fFloatValue3) {
                                            eVar.b(androidx.core.view.accessibility.b.f9874j);
                                        }
                                    }
                                }
                                if (m1.a(tVar2) && (aVar11 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8236i)) != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                                }
                                dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                                if (dVar != null) {
                                    eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                                } else {
                                    arrayList = new ArrayList();
                                    if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                        listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                                        size4 = listJ2.size();
                                        while (i9 < size4) {
                                            tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                            if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                                arrayList.add(tVar3);
                                            }
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                                        if (zH) {
                                            size2 = 1;
                                        } else {
                                            size2 = arrayList.size();
                                        }
                                        if (zH) {
                                            size3 = arrayList.size();
                                        } else {
                                            size3 = 1;
                                        }
                                        eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                                    }
                                }
                                com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                                lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                                androidx.compose.ui.semantics.a aVar17 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                                if (lVar != null && aVar17 != null) {
                                    if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null || androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z7) {
                                        eVar.n("android.widget.HorizontalScrollView");
                                    }
                                    if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        eVar.y(true);
                                    }
                                    if (m1.a(tVar2)) {
                                        if (y.q(lVar)) {
                                            eVar.b(androidx.core.view.accessibility.b.f9873i);
                                            if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            if (z9) {
                                                bVar2 = androidx.core.view.accessibility.b.q;
                                            } else {
                                                bVar2 = androidx.core.view.accessibility.b.o;
                                            }
                                            eVar.b(bVar2);
                                        }
                                        if (y.p(lVar)) {
                                            eVar.b(androidx.core.view.accessibility.b.f9874j);
                                            if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            if (z8) {
                                                bVar = androidx.core.view.accessibility.b.o;
                                            } else {
                                                bVar = androidx.core.view.accessibility.b.q;
                                            }
                                            eVar.b(bVar);
                                        }
                                    }
                                }
                                lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                                if (lVar2 != null || aVar17 == null) {
                                    z4 = true;
                                } else {
                                    if (!((androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null && androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) == null) ? false : true)) {
                                        eVar.n("android.widget.ScrollView");
                                    }
                                    z4 = true;
                                    if (((Number) lVar2.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        eVar.y(true);
                                    }
                                    if (m1.a(tVar2)) {
                                        if (y.q(lVar2)) {
                                            eVar.b(androidx.core.view.accessibility.b.f9873i);
                                            eVar.b(androidx.core.view.accessibility.b.p);
                                        }
                                        if (y.p(lVar2)) {
                                            eVar.b(androidx.core.view.accessibility.b.f9874j);
                                            eVar.b(androidx.core.view.accessibility.b.n);
                                        }
                                    }
                                }
                                if (Build.VERSION.SDK_INT >= 29) {
                                    nVar2 = tVar2.f8248d;
                                    androidx.compose.ui.semantics.k kVar6 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                                    if (m1.a(tVar2) && (kVar6 == null || kVar6.f8227a != 8)) {
                                        aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                                        if (aVar7 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                                        }
                                        aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                                        if (aVar8 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                                        }
                                        aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                                        if (aVar9 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                                        }
                                        aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                                        if (aVar10 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                                        }
                                    }
                                }
                                eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                                if (m1.a(tVar2)) {
                                    aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                                    if (aVar4 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                                    }
                                    aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                                    if (aVar5 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                                    }
                                    aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                                    if (aVar6 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                                    }
                                    a0Var4 = androidx.compose.ui.semantics.m.x;
                                    if (p0Var3.c(a0Var4)) {
                                        list2 = (List) nVar.c(a0Var4);
                                        if (list2.size() < a0Var.b) {
                                            defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                            return null;
                                        }
                                        a1Var3 = new androidx.collection.a1(0);
                                        h0VarA = androidx.collection.t0.a();
                                        a1Var4 = a1Var2;
                                        if (a1Var4.f2099a) {
                                            androidx.collection.b1.a(a1Var4);
                                        }
                                        if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                            z5 = z4;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                            a0Var5 = new androidx.collection.a0();
                                            iArr = a0Var.f2098a;
                                            i12 = a0Var.b;
                                            while (i10 < i12) {
                                                a0Var5.a(iArr[i10]);
                                            }
                                            arrayList2 = new ArrayList();
                                            size6 = list2.size();
                                            i13 = 0;
                                            while (i13 < size6) {
                                                fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                                h0Var.getClass();
                                                int i39 = size6;
                                                str4 = fVar.f8220a;
                                                if (h0Var.d(str4) >= 0) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                if (z6) {
                                                    int iE = h0Var.e(str4);
                                                    a1Var3.d(iE, str4);
                                                    h0VarA.h(iE, str4);
                                                    a0Var5.e(iE);
                                                    eVar.b(new androidx.core.view.accessibility.b(iE, str4));
                                                } else {
                                                    arrayList2.add(fVar);
                                                }
                                                i13++;
                                                size6 = i39;
                                                h0Var = h0Var;
                                            }
                                            size7 = arrayList2.size();
                                            while (i14 < size7) {
                                                androidx.compose.ui.semantics.f fVar10 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                                int iC = a0Var5.c(i14);
                                                String str7 = fVar10.f8220a;
                                                a1Var3.d(iC, str7);
                                                h0VarA.h(iC, str7);
                                                eVar.b(new androidx.core.view.accessibility.b(iC, str7));
                                            }
                                        } else {
                                            size5 = list2.size();
                                            while (i11 < size5) {
                                                androidx.compose.ui.semantics.f fVar11 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                                int iC2 = a0Var.c(i11);
                                                String str8 = fVar11.f8220a;
                                                String str9 = fVar11.f8220a;
                                                a1Var3.d(iC2, str8);
                                                h0VarA.h(iC2, str9);
                                                eVar.b(new androidx.core.view.accessibility.b(iC2, str9));
                                            }
                                        }
                                        yVar.o.d(i7, a1Var3);
                                        a1Var4.d(i7, h0VarA);
                                    }
                                }
                                eVar.x(m1.b(tVar2, resources4));
                                iD = yVar.y.d(i7);
                                if (iD != -1) {
                                    cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                                    if (cVarV2 != null) {
                                        accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                                        uVar = uVar3;
                                    } else {
                                        uVar = uVar3;
                                        accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                                    }
                                    bundle = null;
                                    yVar.a(i7, eVar, yVar.A, null);
                                } else {
                                    bundle = null;
                                    uVar = uVar3;
                                }
                                iD2 = yVar.z.d(i7);
                                if (iD2 != -1 && (cVarV = com.facebook.appevents.c.V(uVar.getAndroidViewsHandler$ui(), iD2)) != null) {
                                    eVar.E(cVarV);
                                    yVar.a(i7, eVar, yVar.B, bundle);
                                }
                                str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                                if (str3 != null) {
                                    eVar.n(str3);
                                }
                                eVar2 = eVar;
                            } else {
                                yVar = yVar2;
                                i8 = 2;
                            }
                            z2 = true;
                            accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                            if (tVar2.o()) {
                                tVarL2 = tVar2.l();
                                tVarL2.getClass();
                            } else {
                                tVarL2 = tVar2;
                            }
                            if (tVarL2.n().f()) {
                                accessibilityNodeInfo4.setVisibleToUser(false);
                            }
                            hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                            if (hVar != null) {
                                i15 = hVar.f8221a;
                                if (i15 == 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    if (i15 == 1) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (!z18) {
                                        i8 = 1;
                                    }
                                } else {
                                    i8 = 1;
                                }
                                accessibilityNodeInfo5.setLiveRegion(i8);
                            }
                            eVar.o(false);
                            aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                            if (aVar != null) {
                                boolean zE5 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                                if (kVar3 == null) {
                                    z13 = false;
                                } else {
                                    z13 = true;
                                }
                                if (z13) {
                                    z14 = true;
                                } else {
                                    if (kVar3 == null) {
                                        z16 = false;
                                    } else {
                                        z16 = true;
                                    }
                                    if (z16) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                }
                                if (z14) {
                                    z15 = true;
                                } else {
                                    z15 = true;
                                }
                                eVar.o(z15);
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                                }
                            }
                            accessibilityNodeInfo4.setLongClickable(false);
                            aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                            if (aVar2 != null) {
                                accessibilityNodeInfo4.setLongClickable(true);
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                                }
                            }
                            aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                            if (aVar3 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                            }
                            if (m1.a(tVar2)) {
                                aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                                if (aVar13 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                                }
                                aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                                if (aVar14 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                                }
                                aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                                if (aVar15 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                                }
                                aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                                if (aVar16 != null) {
                                    primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                                    }
                                }
                            }
                            strK = y.k(tVar2);
                            if (strK != null) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (!z3) {
                                accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                                aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                                if (aVar12 != null) {
                                    str5 = aVar12.f8214a;
                                } else {
                                    str5 = null;
                                }
                                eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                                eVar.a(256);
                                eVar.a(512);
                                accessibilityNodeInfo4.setMovementGranularities(11);
                                list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list3 != null) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                        f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                        if (f0VarD != null) {
                                            nVarX = f0VarD.x();
                                            if (nVarX != null) {
                                                zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                            } else {
                                                zE = false;
                                            }
                                            if (zE) {
                                            }
                                        }
                                    } else {
                                        f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                        if (f0VarD != null) {
                                            nVarX = f0VarD.x();
                                            if (nVarX != null) {
                                                zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                            } else {
                                                zE = false;
                                            }
                                            if (zE) {
                                            }
                                        }
                                    }
                                    if (!z12) {
                                        accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                    }
                                }
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                arrayList3 = new ArrayList();
                                arrayList3.add("androidx.compose.ui.semantics.id");
                                charSequenceH = eVar.h();
                                if (charSequenceH != null) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (!z10) {
                                    arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                }
                                if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                                    arrayList3.add("androidx.compose.ui.semantics.testTag");
                                }
                                if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                                    arrayList3.add("androidx.compose.ui.semantics.shapeType");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                                }
                                eVar.k(arrayList3);
                            }
                            jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                            if (jVar != null) {
                                f2 = jVar.f8226a;
                                fVar2 = jVar.b;
                                a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                                if (p0Var3.c(a0Var6)) {
                                    eVar.n("android.widget.SeekBar");
                                } else {
                                    eVar.n("android.widget.ProgressBar");
                                }
                                if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                                    accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                                }
                                if (p0Var3.c(a0Var6)) {
                                    fFloatValue = ((Number) fVar2.a()).floatValue();
                                    fFloatValue2 = ((Number) fVar2.b()).floatValue();
                                    if (fFloatValue < fFloatValue2) {
                                        fFloatValue = fFloatValue2;
                                    }
                                    if (f2 < fFloatValue) {
                                        eVar.b(androidx.core.view.accessibility.b.f9873i);
                                    }
                                    fFloatValue3 = ((Number) fVar2.b()).floatValue();
                                    fFloatValue4 = ((Number) fVar2.a()).floatValue();
                                    if (fFloatValue3 > fFloatValue4) {
                                        fFloatValue3 = fFloatValue4;
                                    }
                                    if (f2 > fFloatValue3) {
                                        eVar.b(androidx.core.view.accessibility.b.f9874j);
                                    }
                                }
                            }
                            if (m1.a(tVar2)) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                            }
                            dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                            if (dVar != null) {
                                eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                            } else {
                                arrayList = new ArrayList();
                                if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                    listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                                    size4 = listJ2.size();
                                    while (i9 < size4) {
                                        tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                        if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                            arrayList.add(tVar3);
                                        }
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                                    if (zH) {
                                        size2 = 1;
                                    } else {
                                        size2 = arrayList.size();
                                    }
                                    if (zH) {
                                        size3 = arrayList.size();
                                    } else {
                                        size3 = 1;
                                    }
                                    eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                                }
                            }
                            com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                            lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                            androidx.compose.ui.semantics.a aVar18 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                            if (lVar != null) {
                                if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                                    z7 = true;
                                } else {
                                    z7 = true;
                                }
                                if (!z7) {
                                    eVar.n("android.widget.HorizontalScrollView");
                                }
                                if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    eVar.y(true);
                                }
                                if (m1.a(tVar2)) {
                                    if (y.q(lVar)) {
                                        eVar.b(androidx.core.view.accessibility.b.f9873i);
                                        if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (z9) {
                                            bVar2 = androidx.core.view.accessibility.b.q;
                                        } else {
                                            bVar2 = androidx.core.view.accessibility.b.o;
                                        }
                                        eVar.b(bVar2);
                                    }
                                    if (y.p(lVar)) {
                                        eVar.b(androidx.core.view.accessibility.b.f9874j);
                                        if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            bVar = androidx.core.view.accessibility.b.o;
                                        } else {
                                            bVar = androidx.core.view.accessibility.b.q;
                                        }
                                        eVar.b(bVar);
                                    }
                                }
                            }
                            lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                            if (lVar2 != null) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            if (Build.VERSION.SDK_INT >= 29) {
                                nVar2 = tVar2.f8248d;
                                androidx.compose.ui.semantics.k kVar7 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                                if (m1.a(tVar2)) {
                                    aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                                    if (aVar7 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                                    }
                                    aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                                    if (aVar8 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                                    }
                                    aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                                    if (aVar9 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                                    }
                                    aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                                    if (aVar10 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                                    }
                                }
                            }
                            eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                            if (m1.a(tVar2)) {
                                aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                                if (aVar4 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                                }
                                aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                                if (aVar5 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                                }
                                aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                                if (aVar6 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                                }
                                a0Var4 = androidx.compose.ui.semantics.m.x;
                                if (p0Var3.c(a0Var4)) {
                                    list2 = (List) nVar.c(a0Var4);
                                    if (list2.size() < a0Var.b) {
                                        defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                        return null;
                                    }
                                    a1Var3 = new androidx.collection.a1(0);
                                    h0VarA = androidx.collection.t0.a();
                                    a1Var4 = a1Var2;
                                    if (a1Var4.f2099a) {
                                        androidx.collection.b1.a(a1Var4);
                                    }
                                    if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                        z5 = z4;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                        a0Var5 = new androidx.collection.a0();
                                        iArr = a0Var.f2098a;
                                        i12 = a0Var.b;
                                        while (i10 < i12) {
                                            a0Var5.a(iArr[i10]);
                                        }
                                        arrayList2 = new ArrayList();
                                        size6 = list2.size();
                                        i13 = 0;
                                        while (i13 < size6) {
                                            fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                            h0Var.getClass();
                                            int i310 = size6;
                                            str4 = fVar.f8220a;
                                            if (h0Var.d(str4) >= 0) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                int iE2 = h0Var.e(str4);
                                                a1Var3.d(iE2, str4);
                                                h0VarA.h(iE2, str4);
                                                a0Var5.e(iE2);
                                                eVar.b(new androidx.core.view.accessibility.b(iE2, str4));
                                            } else {
                                                arrayList2.add(fVar);
                                            }
                                            i13++;
                                            size6 = i310;
                                            h0Var = h0Var;
                                        }
                                        size7 = arrayList2.size();
                                        while (i14 < size7) {
                                            androidx.compose.ui.semantics.f fVar12 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                            int iC3 = a0Var5.c(i14);
                                            String str10 = fVar12.f8220a;
                                            a1Var3.d(iC3, str10);
                                            h0VarA.h(iC3, str10);
                                            eVar.b(new androidx.core.view.accessibility.b(iC3, str10));
                                        }
                                    } else {
                                        size5 = list2.size();
                                        while (i11 < size5) {
                                            androidx.compose.ui.semantics.f fVar13 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                            int iC4 = a0Var.c(i11);
                                            String str11 = fVar13.f8220a;
                                            String str12 = fVar13.f8220a;
                                            a1Var3.d(iC4, str11);
                                            h0VarA.h(iC4, str12);
                                            eVar.b(new androidx.core.view.accessibility.b(iC4, str12));
                                        }
                                    }
                                    yVar.o.d(i7, a1Var3);
                                    a1Var4.d(i7, h0VarA);
                                }
                            }
                            eVar.x(m1.b(tVar2, resources4));
                            iD = yVar.y.d(i7);
                            if (iD != -1) {
                                cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                                if (cVarV2 != null) {
                                    accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                                    uVar = uVar3;
                                } else {
                                    uVar = uVar3;
                                    accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                                }
                                bundle = null;
                                yVar.a(i7, eVar, yVar.A, null);
                            } else {
                                bundle = null;
                                uVar = uVar3;
                            }
                            iD2 = yVar.z.d(i7);
                            if (iD2 != -1) {
                                eVar.E(cVarV);
                                yVar.a(i7, eVar, yVar.B, bundle);
                            }
                            str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                            if (str3 != null) {
                                eVar.n(str3);
                            }
                            eVar2 = eVar;
                        } else {
                            accessibilityManager = accessibilityManager2;
                            i32 = 4;
                        }
                        if (i31 == i32) {
                            eVar.w(resources.getString(androidx.compose.ui.t.tab));
                        } else {
                            if (i31 == 2) {
                                eVar.w(resources.getString(androidx.compose.ui.t.switch_role));
                            } else {
                                strH0 = com.facebook.appevents.c.H0(i31);
                                a1Var2 = a1Var;
                                if (i31 == 5 || tVar7.q() || nVar.f8242c) {
                                    eVar.n(strH0);
                                }
                            }
                            accessibilityNodeInfoObtain.setPackageName(uVar3.getContext().getPackageName());
                            accessibilityNodeInfoObtain.setImportantForAccessibility(androidx.compose.ui.semantics.o.g(tVar7));
                            if (i3 >= 34) {
                                zA = androidx.compose.foundation.text.input.internal.k.a(accessibilityManager);
                            } else {
                                zA = true;
                            }
                            listJ = androidx.compose.ui.semantics.t.j(4, tVar7);
                            size = listJ.size();
                            z = zA;
                            i4 = 0;
                            i5 = 0;
                            while (true) {
                                accessibilityNodeInfo = eVar.f9883a;
                                if (i5 < size) {
                                    break;
                                    break;
                                }
                                int i311 = size;
                                tVar5 = (androidx.compose.ui.semantics.t) listJ.get(i5);
                                List list6 = listJ;
                                pVarJ = yVar2.j();
                                int i312 = i5;
                                i30 = tVar5.f8250f;
                                if (pVarJ.a(i30)) {
                                    cVar2 = uVar3.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(tVar5.f8247c);
                                    if (i30 != -1) {
                                        if (cVar2 != null) {
                                            accessibilityNodeInfoObtain.addChild(cVar2);
                                        } else {
                                            uVar2 = (androidx.compose.ui.semantics.u) yVar2.j().b(i30);
                                            if (uVar2 != null) {
                                                zE2 = false;
                                            } else {
                                                zE2 = false;
                                            }
                                            if (z) {
                                                accessibilityNodeInfo.addChild(uVar3, i30);
                                            } else {
                                                accessibilityNodeInfo.addChild(uVar3, i30);
                                            }
                                        }
                                        zVar.f(i30, i4);
                                        i4++;
                                    }
                                }
                                i5 = i312 + 1;
                                listJ = list6;
                                size = i311;
                            }
                            if (i2 == yVar2.f8167h) {
                                accessibilityNodeInfo.setAccessibilityFocused(true);
                                eVar.b(androidx.core.view.accessibility.b.f9872h);
                            } else {
                                accessibilityNodeInfo.setAccessibilityFocused(false);
                                eVar.b(androidx.core.view.accessibility.b.f9871g);
                            }
                            hVarG = m1.g(tVar7);
                            if (hVarG != null) {
                                fontFamilyResolver = uVar3.getFontFamilyResolver();
                                density = uVar3.getDensity();
                                cVar = yVar2.C;
                                String str13 = hVarG.b;
                                list4 = hVarG.f8469a;
                                spannableString2 = new SpannableString(str13);
                                arrayList4 = hVarG.f8470c;
                                if (arrayList4 != null) {
                                    size13 = arrayList4.size();
                                    i23 = 0;
                                    while (i23 < size13) {
                                        int i313 = size13;
                                        androidx.compose.ui.text.f fVar14 = (androidx.compose.ui.text.f) arrayList4.get(i23);
                                        ArrayList arrayList8 = arrayList4;
                                        androidx.compose.ui.text.s0 s0Var2 = (androidx.compose.ui.text.s0) fVar14.f8400a;
                                        i24 = fVar14.b;
                                        i25 = fVar14.f8401c;
                                        int i314 = i23;
                                        s0VarA = androidx.compose.ui.text.s0.a(s0Var2, 0L, 0L, null, null, 0L, null, 65503);
                                        androidx.compose.ui.text.style.n nVar5 = s0VarA.f8633a;
                                        oVar = s0VarA.f8641j;
                                        androidx.compose.ui.semantics.k kVar8 = kVar;
                                        kVar4 = s0VarA.f8644m;
                                        androidx.compose.ui.semantics.t tVar9 = tVar7;
                                        iVar = s0VarA.f8637f;
                                        Resources resources5 = resources;
                                        pVar = s0VarA.f8635d;
                                        androidx.collection.p0 p0Var5 = p0Var;
                                        AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfoObtain;
                                        kotlin.jvm.internal.u.b0(spannableString2, nVar5.b(), i24, i25);
                                        spannableString4 = spannableString2;
                                        kotlin.jvm.internal.u.c0(spannableString4, s0VarA.b, density, i24, i25);
                                        tVar4 = s0VarA.f8634c;
                                        if (tVar4 == null) {
                                            if (tVar4 == null) {
                                                tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                            }
                                            if (pVar != null) {
                                                i26 = pVar.f8446a;
                                            } else {
                                                i26 = 0;
                                            }
                                            StyleSpan styleSpan2 = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                            i27 = 33;
                                            spannableString4.setSpan(styleSpan2, i24, i25, 33);
                                        } else {
                                            if (tVar4 == null) {
                                                tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                            }
                                            if (pVar != null) {
                                                i26 = pVar.f8446a;
                                            } else {
                                                i26 = 0;
                                            }
                                            StyleSpan styleSpan3 = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                            i27 = 33;
                                            spannableString4.setSpan(styleSpan3, i24, i25, 33);
                                        }
                                        if (iVar == null) {
                                            if (iVar instanceof androidx.compose.ui.text.font.v) {
                                                spannableString4.setSpan(new TypefaceSpan(((androidx.compose.ui.text.font.v) iVar).f8462f), i24, i25, i27);
                                            } else if (Build.VERSION.SDK_INT >= 28) {
                                                qVar = s0VarA.f8636e;
                                                if (qVar != null) {
                                                    i29 = qVar.f8447a;
                                                } else {
                                                    i29 = Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
                                                }
                                                Object value2 = ((androidx.compose.ui.text.font.k) fontFamilyResolver).b(iVar, androidx.compose.ui.text.font.t.f8453g, 0, i29).getValue();
                                                value2.getClass();
                                                i27 = 33;
                                                spannableString4.setSpan(androidx.compose.foundation.text.contextmenu.internal.z.r((Typeface) value2), i24, i25, 33);
                                            } else {
                                                i27 = 33;
                                            }
                                        }
                                        if (kVar4 != null) {
                                            i28 = kVar4.f8662a;
                                            if ((i28 | 1) == i28) {
                                                spannableString4.setSpan(new UnderlineSpan(), i24, i25, i27);
                                            }
                                            if ((i28 | 2) == i28) {
                                                spannableString4.setSpan(new StrikethroughSpan(), i24, i25, i27);
                                            }
                                        }
                                        if (oVar != null) {
                                            spannableString4.setSpan(new ScaleXSpan(oVar.f8666a), i24, i25, i27);
                                        }
                                        bVar3 = s0VarA.f8642k;
                                        if (bVar3 != null) {
                                            spannableString4.setSpan(coil3.network.g.H(bVar3), i24, i25, i27);
                                        }
                                        j2 = s0VarA.f8643l;
                                        if (j2 != 16) {
                                            spannableString4.setSpan(new BackgroundColorSpan(androidx.compose.ui.graphics.i0.o(j2)), i24, i25, i27);
                                        }
                                        i23 = i314 + 1;
                                        spannableString2 = spannableString4;
                                        accessibilityNodeInfo = accessibilityNodeInfo;
                                        size13 = i313;
                                        arrayList4 = arrayList8;
                                        kVar = kVar8;
                                        tVar7 = tVar9;
                                        resources = resources5;
                                        accessibilityNodeInfoObtain = accessibilityNodeInfo7;
                                        p0Var = p0Var5;
                                    }
                                }
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                tVar = tVar7;
                                kVar2 = kVar;
                                p0Var2 = p0Var;
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                                spannableString3 = spannableString2;
                                resources2 = resources;
                                int length3 = str13.length();
                                if (list4 != null) {
                                    arrayList5 = new ArrayList(list4.size());
                                    size12 = list4.size();
                                    while (i22 < size12) {
                                        Object obj4 = list4.get(i22);
                                        fVar5 = (androidx.compose.ui.text.f) obj4;
                                        if (!(fVar5.f8400a instanceof androidx.compose.ui.text.e1)) {
                                        }
                                    }
                                } else {
                                    arrayList5 = EmptyList.f87280a;
                                }
                                arrayList5.getClass();
                                size8 = ((Collection) arrayList5).size();
                                while (i16 < size8) {
                                    androidx.compose.ui.text.f fVar15 = (androidx.compose.ui.text.f) arrayList5.get(i16);
                                    spannableString3.setSpan(coil3.svg.internal.a.V((androidx.compose.ui.text.e1) fVar15.f8400a), fVar15.b, fVar15.f8401c, 33);
                                }
                                int length4 = str13.length();
                                if (list4 != null) {
                                    arrayList6 = new ArrayList(list4.size());
                                    size11 = list4.size();
                                    while (i21 < size11) {
                                        Object obj5 = list4.get(i21);
                                        fVar4 = (androidx.compose.ui.text.f) obj5;
                                        if (!(fVar4.f8400a instanceof androidx.compose.ui.text.d1)) {
                                        }
                                    }
                                } else {
                                    arrayList6 = EmptyList.f87280a;
                                }
                                arrayList6.getClass();
                                size9 = ((Collection) arrayList6).size();
                                while (i17 < size9) {
                                    androidx.compose.ui.text.f fVar16 = (androidx.compose.ui.text.f) arrayList6.get(i17);
                                    d1Var = (androidx.compose.ui.text.d1) fVar16.f8400a;
                                    int i315 = fVar16.b;
                                    int i316 = fVar16.f8401c;
                                    weakHashMap2 = (WeakHashMap) cVar.b;
                                    uRLSpan = weakHashMap2.get(d1Var);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(d1Var.a());
                                        weakHashMap2.put(d1Var, uRLSpan);
                                    }
                                    spannableString3.setSpan((URLSpan) uRLSpan, i315, i316, 33);
                                }
                                listA = hVarG.a(str13.length());
                                size10 = listA.size();
                                while (i18 < size10) {
                                    fVar3 = (androidx.compose.ui.text.f) listA.get(i18);
                                    i19 = fVar3.b;
                                    obj = fVar3.f8400a;
                                    i20 = fVar3.f8401c;
                                    if (i19 != i20) {
                                        vVar = (androidx.compose.ui.text.v) obj;
                                        if (vVar instanceof androidx.compose.ui.text.u) {
                                            weakHashMap = (WeakHashMap) cVar.f16242d;
                                            gVar = weakHashMap.get(fVar3);
                                            if (gVar == null) {
                                                gVar = new androidx.compose.ui.text.platform.g(vVar);
                                                weakHashMap.put(fVar3, gVar);
                                            }
                                            spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                        } else {
                                            weakHashMap = (WeakHashMap) cVar.f16242d;
                                            gVar = weakHashMap.get(fVar3);
                                            if (gVar == null) {
                                                gVar = new androidx.compose.ui.text.platform.g(vVar);
                                                weakHashMap.put(fVar3, gVar);
                                            }
                                            spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                        }
                                    }
                                }
                                spannableString = (SpannableString) y.G(spannableString3);
                            } else {
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                tVar = tVar7;
                                kVar2 = kVar;
                                p0Var2 = p0Var;
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                                zVar = zVar;
                                resources2 = resources;
                                spannableString = null;
                            }
                            eVar.B(spannableString);
                            a0Var2 = androidx.compose.ui.semantics.w.M;
                            p0Var3 = p0Var2;
                            if (p0Var3.c(a0Var2)) {
                                accessibilityNodeInfo5 = accessibilityNodeInfo3;
                                accessibilityNodeInfo5.setContentInvalid(true);
                                accessibilityNodeInfo4 = accessibilityNodeInfo2;
                                accessibilityNodeInfo4.setError((CharSequence) androidx.compose.ui.semantics.o.e(nVar, a0Var2));
                            } else {
                                accessibilityNodeInfo4 = accessibilityNodeInfo2;
                                accessibilityNodeInfo5 = accessibilityNodeInfo3;
                            }
                            tVar2 = tVar;
                            Resources resources6 = resources2;
                            strF = m1.f(tVar2, resources6);
                            if (Build.VERSION.SDK_INT >= 30) {
                                androidx.core.view.i.c(accessibilityNodeInfo4, strF);
                            } else {
                                accessibilityNodeInfo4.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strF);
                            }
                            eVar.m(m1.e(tVar2));
                            toggleableState = (ToggleableState) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.K);
                            if (toggleableState != null) {
                                if (toggleableState == ToggleableState.On) {
                                    accessibilityNodeInfo4.setChecked(true);
                                } else if (toggleableState == ToggleableState.Off) {
                                    accessibilityNodeInfo4.setChecked(false);
                                }
                            }
                            bool = (Boolean) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J);
                            if (bool != null) {
                                zBooleanValue2 = bool.booleanValue();
                                if (kVar2 == null) {
                                    kVar3 = kVar2;
                                    i6 = 4;
                                } else {
                                    kVar3 = kVar2;
                                    i6 = 4;
                                    if (kVar3.f8227a == 4) {
                                        eVar.z(zBooleanValue2);
                                    }
                                }
                                accessibilityNodeInfo4.setChecked(zBooleanValue2);
                            } else {
                                kVar3 = kVar2;
                                i6 = 4;
                            }
                            if (nVar.f8242c) {
                                list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list != null) {
                                    str = (String) CollectionsKt.firstOrNull(list);
                                } else {
                                    str = null;
                                }
                                eVar.r(str);
                            } else {
                                list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list != null) {
                                    str = (String) CollectionsKt.firstOrNull(list);
                                } else {
                                    str = null;
                                }
                                eVar.r(str);
                            }
                            str2 = (String) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.A);
                            if (str2 != null) {
                                tVarL3 = tVar2;
                                while (true) {
                                    if (tVarL3 != null) {
                                        zBooleanValue = false;
                                        break;
                                    }
                                    nVar3 = tVarL3.f8248d;
                                    a0Var7 = androidx.compose.ui.semantics.x.f8267a;
                                    if (nVar3.f8241a.c(a0Var7)) {
                                        zBooleanValue = ((Boolean) nVar3.c(a0Var7)).booleanValue();
                                        break;
                                    }
                                    tVarL3 = tVarL3.l();
                                }
                                if (zBooleanValue) {
                                    accessibilityNodeInfo5.setViewIdResourceName(str2);
                                }
                            }
                            if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8261h)) != null) {
                                eVar.t(true);
                            }
                            if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8262i)) != null) {
                                eVar.C();
                            }
                            i7 = i2;
                            if (i7 != -1) {
                                iD3 = zVar.d(tVar2.f8250f);
                                if (iD3 != -1) {
                                    accessibilityNodeInfo5.setDrawingOrder(iD3);
                                } else {
                                    Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                                }
                            }
                            accessibilityNodeInfo5.setPassword(p0Var3.c(androidx.compose.ui.semantics.w.L));
                            Object objE2 = androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.O);
                            bool2 = Boolean.TRUE;
                            accessibilityNodeInfo5.setEditable(Intrinsics.e(objE2, bool2));
                            num = (Integer) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.P);
                            if (num != null) {
                                iIntValue2 = num.intValue();
                            } else {
                                iIntValue2 = -1;
                            }
                            accessibilityNodeInfo4.setMaxTextLength(iIntValue2);
                            eVar.s(m1.a(tVar2));
                            a0Var3 = androidx.compose.ui.semantics.w.f8265l;
                            accessibilityNodeInfo4.setFocusable(p0Var3.c(a0Var3));
                            if (accessibilityNodeInfo5.isFocusable()) {
                                accessibilityNodeInfo4.setFocused(((Boolean) nVar.c(a0Var3)).booleanValue());
                                if (accessibilityNodeInfo5.isFocused()) {
                                    i8 = 2;
                                    eVar.a(2);
                                    yVar = yVar2;
                                    yVar.f8168i = i7;
                                } else {
                                    yVar = yVar2;
                                    i8 = 2;
                                    z2 = true;
                                    eVar.a(1);
                                }
                                accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                                if (tVar2.o()) {
                                    tVarL2 = tVar2.l();
                                    tVarL2.getClass();
                                } else {
                                    tVarL2 = tVar2;
                                }
                                if (tVarL2.n().f()) {
                                    accessibilityNodeInfo4.setVisibleToUser(false);
                                }
                                hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                                if (hVar != null) {
                                    i15 = hVar.f8221a;
                                    if (i15 == 0) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    if (z17) {
                                        if (i15 == 1) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        if (!z18) {
                                            i8 = 1;
                                        }
                                    } else {
                                        i8 = 1;
                                    }
                                    accessibilityNodeInfo5.setLiveRegion(i8);
                                }
                                eVar.o(false);
                                aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                                if (aVar != null) {
                                    boolean zE6 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                                    if (kVar3 == null) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (z13) {
                                        z14 = true;
                                    } else {
                                        if (kVar3 == null) {
                                            z16 = false;
                                        } else {
                                            z16 = true;
                                        }
                                        if (z16) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                    }
                                    if (z14) {
                                        z15 = true;
                                    } else {
                                        z15 = true;
                                    }
                                    eVar.o(z15);
                                    if (m1.a(tVar2)) {
                                        eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                                    }
                                }
                                accessibilityNodeInfo4.setLongClickable(false);
                                aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                                if (aVar2 != null) {
                                    accessibilityNodeInfo4.setLongClickable(true);
                                    if (m1.a(tVar2)) {
                                        eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                                    }
                                }
                                aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                                if (aVar3 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                                }
                                if (m1.a(tVar2)) {
                                    aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                                    if (aVar13 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                                    }
                                    aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                                    if (aVar14 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                                    }
                                    aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                                    if (aVar15 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                                    }
                                    aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                                    if (aVar16 != null) {
                                        primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                                        if (primaryClipDescription != null) {
                                            zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                        } else {
                                            zHasMimeType = false;
                                        }
                                        if (zHasMimeType) {
                                            eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                                        }
                                    }
                                }
                                strK = y.k(tVar2);
                                if (strK != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                                    aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                                    if (aVar12 != null) {
                                        str5 = aVar12.f8214a;
                                    } else {
                                        str5 = null;
                                    }
                                    eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                                    eVar.a(256);
                                    eVar.a(512);
                                    accessibilityNodeInfo4.setMovementGranularities(11);
                                    list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                    if (list3 != null) {
                                        z11 = true;
                                    } else {
                                        z11 = true;
                                    }
                                    if (z11) {
                                        if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                            f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                            if (f0VarD != null) {
                                                nVarX = f0VarD.x();
                                                if (nVarX != null) {
                                                    zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                                } else {
                                                    zE = false;
                                                }
                                                if (zE) {
                                                }
                                            }
                                        } else {
                                            f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                            if (f0VarD != null) {
                                                nVarX = f0VarD.x();
                                                if (nVarX != null) {
                                                    zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                                } else {
                                                    zE = false;
                                                }
                                                if (zE) {
                                                }
                                            }
                                        }
                                        if (!z12) {
                                            accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                        }
                                    }
                                }
                                if (Build.VERSION.SDK_INT >= 26) {
                                    arrayList3 = new ArrayList();
                                    arrayList3.add("androidx.compose.ui.semantics.id");
                                    charSequenceH = eVar.h();
                                    if (charSequenceH != null) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                    }
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                                        arrayList3.add("androidx.compose.ui.semantics.testTag");
                                    }
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                                        arrayList3.add("androidx.compose.ui.semantics.shapeType");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                                    }
                                    eVar.k(arrayList3);
                                }
                                jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                                if (jVar != null) {
                                    f2 = jVar.f8226a;
                                    fVar2 = jVar.b;
                                    a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                                    if (p0Var3.c(a0Var6)) {
                                        eVar.n("android.widget.SeekBar");
                                    } else {
                                        eVar.n("android.widget.ProgressBar");
                                    }
                                    if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                                        accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                                    }
                                    if (p0Var3.c(a0Var6)) {
                                        fFloatValue = ((Number) fVar2.a()).floatValue();
                                        fFloatValue2 = ((Number) fVar2.b()).floatValue();
                                        if (fFloatValue < fFloatValue2) {
                                            fFloatValue = fFloatValue2;
                                        }
                                        if (f2 < fFloatValue) {
                                            eVar.b(androidx.core.view.accessibility.b.f9873i);
                                        }
                                        fFloatValue3 = ((Number) fVar2.b()).floatValue();
                                        fFloatValue4 = ((Number) fVar2.a()).floatValue();
                                        if (fFloatValue3 > fFloatValue4) {
                                            fFloatValue3 = fFloatValue4;
                                        }
                                        if (f2 > fFloatValue3) {
                                            eVar.b(androidx.core.view.accessibility.b.f9874j);
                                        }
                                    }
                                }
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                                }
                                dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                                if (dVar != null) {
                                    eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                                } else {
                                    arrayList = new ArrayList();
                                    if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                        listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                                        size4 = listJ2.size();
                                        while (i9 < size4) {
                                            tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                            if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                                arrayList.add(tVar3);
                                            }
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                                        if (zH) {
                                            size2 = 1;
                                        } else {
                                            size2 = arrayList.size();
                                        }
                                        if (zH) {
                                            size3 = arrayList.size();
                                        } else {
                                            size3 = 1;
                                        }
                                        eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                                    }
                                }
                                com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                                lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                                androidx.compose.ui.semantics.a aVar19 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                                if (lVar != null) {
                                    if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                                        z7 = true;
                                    } else {
                                        z7 = true;
                                    }
                                    if (!z7) {
                                        eVar.n("android.widget.HorizontalScrollView");
                                    }
                                    if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        eVar.y(true);
                                    }
                                    if (m1.a(tVar2)) {
                                        if (y.q(lVar)) {
                                            eVar.b(androidx.core.view.accessibility.b.f9873i);
                                            if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            if (z9) {
                                                bVar2 = androidx.core.view.accessibility.b.q;
                                            } else {
                                                bVar2 = androidx.core.view.accessibility.b.o;
                                            }
                                            eVar.b(bVar2);
                                        }
                                        if (y.p(lVar)) {
                                            eVar.b(androidx.core.view.accessibility.b.f9874j);
                                            if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            if (z8) {
                                                bVar = androidx.core.view.accessibility.b.o;
                                            } else {
                                                bVar = androidx.core.view.accessibility.b.q;
                                            }
                                            eVar.b(bVar);
                                        }
                                    }
                                }
                                lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                                if (lVar2 != null) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                if (Build.VERSION.SDK_INT >= 29) {
                                    nVar2 = tVar2.f8248d;
                                    androidx.compose.ui.semantics.k kVar9 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                                    if (m1.a(tVar2)) {
                                        aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                                        if (aVar7 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                                        }
                                        aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                                        if (aVar8 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                                        }
                                        aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                                        if (aVar9 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                                        }
                                        aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                                        if (aVar10 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                                        }
                                    }
                                }
                                eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                                if (m1.a(tVar2)) {
                                    aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                                    if (aVar4 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                                    }
                                    aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                                    if (aVar5 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                                    }
                                    aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                                    if (aVar6 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                                    }
                                    a0Var4 = androidx.compose.ui.semantics.m.x;
                                    if (p0Var3.c(a0Var4)) {
                                        list2 = (List) nVar.c(a0Var4);
                                        if (list2.size() < a0Var.b) {
                                            defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                            return null;
                                        }
                                        a1Var3 = new androidx.collection.a1(0);
                                        h0VarA = androidx.collection.t0.a();
                                        a1Var4 = a1Var2;
                                        if (a1Var4.f2099a) {
                                            androidx.collection.b1.a(a1Var4);
                                        }
                                        if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                            z5 = z4;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                            a0Var5 = new androidx.collection.a0();
                                            iArr = a0Var.f2098a;
                                            i12 = a0Var.b;
                                            while (i10 < i12) {
                                                a0Var5.a(iArr[i10]);
                                            }
                                            arrayList2 = new ArrayList();
                                            size6 = list2.size();
                                            i13 = 0;
                                            while (i13 < size6) {
                                                fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                                h0Var.getClass();
                                                int i317 = size6;
                                                str4 = fVar.f8220a;
                                                if (h0Var.d(str4) >= 0) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                if (z6) {
                                                    int iE3 = h0Var.e(str4);
                                                    a1Var3.d(iE3, str4);
                                                    h0VarA.h(iE3, str4);
                                                    a0Var5.e(iE3);
                                                    eVar.b(new androidx.core.view.accessibility.b(iE3, str4));
                                                } else {
                                                    arrayList2.add(fVar);
                                                }
                                                i13++;
                                                size6 = i317;
                                                h0Var = h0Var;
                                            }
                                            size7 = arrayList2.size();
                                            while (i14 < size7) {
                                                androidx.compose.ui.semantics.f fVar17 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                                int iC5 = a0Var5.c(i14);
                                                String str14 = fVar17.f8220a;
                                                a1Var3.d(iC5, str14);
                                                h0VarA.h(iC5, str14);
                                                eVar.b(new androidx.core.view.accessibility.b(iC5, str14));
                                            }
                                        } else {
                                            size5 = list2.size();
                                            while (i11 < size5) {
                                                androidx.compose.ui.semantics.f fVar18 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                                int iC6 = a0Var.c(i11);
                                                String str15 = fVar18.f8220a;
                                                String str16 = fVar18.f8220a;
                                                a1Var3.d(iC6, str15);
                                                h0VarA.h(iC6, str16);
                                                eVar.b(new androidx.core.view.accessibility.b(iC6, str16));
                                            }
                                        }
                                        yVar.o.d(i7, a1Var3);
                                        a1Var4.d(i7, h0VarA);
                                    }
                                }
                                eVar.x(m1.b(tVar2, resources6));
                                iD = yVar.y.d(i7);
                                if (iD != -1) {
                                    cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                                    if (cVarV2 != null) {
                                        accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                                        uVar = uVar3;
                                    } else {
                                        uVar = uVar3;
                                        accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                                    }
                                    bundle = null;
                                    yVar.a(i7, eVar, yVar.A, null);
                                } else {
                                    bundle = null;
                                    uVar = uVar3;
                                }
                                iD2 = yVar.z.d(i7);
                                if (iD2 != -1) {
                                    eVar.E(cVarV);
                                    yVar.a(i7, eVar, yVar.B, bundle);
                                }
                                str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                                if (str3 != null) {
                                    eVar.n(str3);
                                }
                                eVar2 = eVar;
                            } else {
                                yVar = yVar2;
                                i8 = 2;
                            }
                            z2 = true;
                            accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                            if (tVar2.o()) {
                                tVarL2 = tVar2.l();
                                tVarL2.getClass();
                            } else {
                                tVarL2 = tVar2;
                            }
                            if (tVarL2.n().f()) {
                                accessibilityNodeInfo4.setVisibleToUser(false);
                            }
                            hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                            if (hVar != null) {
                                i15 = hVar.f8221a;
                                if (i15 == 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    if (i15 == 1) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (!z18) {
                                        i8 = 1;
                                    }
                                } else {
                                    i8 = 1;
                                }
                                accessibilityNodeInfo5.setLiveRegion(i8);
                            }
                            eVar.o(false);
                            aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                            if (aVar != null) {
                                boolean zE7 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                                if (kVar3 == null) {
                                    z13 = false;
                                } else {
                                    z13 = true;
                                }
                                if (z13) {
                                    z14 = true;
                                } else {
                                    if (kVar3 == null) {
                                        z16 = false;
                                    } else {
                                        z16 = true;
                                    }
                                    if (z16) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                }
                                if (z14) {
                                    z15 = true;
                                } else {
                                    z15 = true;
                                }
                                eVar.o(z15);
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                                }
                            }
                            accessibilityNodeInfo4.setLongClickable(false);
                            aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                            if (aVar2 != null) {
                                accessibilityNodeInfo4.setLongClickable(true);
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                                }
                            }
                            aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                            if (aVar3 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                            }
                            if (m1.a(tVar2)) {
                                aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                                if (aVar13 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                                }
                                aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                                if (aVar14 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                                }
                                aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                                if (aVar15 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                                }
                                aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                                if (aVar16 != null) {
                                    primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                                    }
                                }
                            }
                            strK = y.k(tVar2);
                            if (strK != null) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (!z3) {
                                accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                                aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                                if (aVar12 != null) {
                                    str5 = aVar12.f8214a;
                                } else {
                                    str5 = null;
                                }
                                eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                                eVar.a(256);
                                eVar.a(512);
                                accessibilityNodeInfo4.setMovementGranularities(11);
                                list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list3 != null) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                        f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                        if (f0VarD != null) {
                                            nVarX = f0VarD.x();
                                            if (nVarX != null) {
                                                zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                            } else {
                                                zE = false;
                                            }
                                            if (zE) {
                                            }
                                        }
                                    } else {
                                        f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                        if (f0VarD != null) {
                                            nVarX = f0VarD.x();
                                            if (nVarX != null) {
                                                zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                            } else {
                                                zE = false;
                                            }
                                            if (zE) {
                                            }
                                        }
                                    }
                                    if (!z12) {
                                        accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                    }
                                }
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                arrayList3 = new ArrayList();
                                arrayList3.add("androidx.compose.ui.semantics.id");
                                charSequenceH = eVar.h();
                                if (charSequenceH != null) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (!z10) {
                                    arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                }
                                if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                                    arrayList3.add("androidx.compose.ui.semantics.testTag");
                                }
                                if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                                    arrayList3.add("androidx.compose.ui.semantics.shapeType");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                                }
                                eVar.k(arrayList3);
                            }
                            jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                            if (jVar != null) {
                                f2 = jVar.f8226a;
                                fVar2 = jVar.b;
                                a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                                if (p0Var3.c(a0Var6)) {
                                    eVar.n("android.widget.SeekBar");
                                } else {
                                    eVar.n("android.widget.ProgressBar");
                                }
                                if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                                    accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                                }
                                if (p0Var3.c(a0Var6)) {
                                    fFloatValue = ((Number) fVar2.a()).floatValue();
                                    fFloatValue2 = ((Number) fVar2.b()).floatValue();
                                    if (fFloatValue < fFloatValue2) {
                                        fFloatValue = fFloatValue2;
                                    }
                                    if (f2 < fFloatValue) {
                                        eVar.b(androidx.core.view.accessibility.b.f9873i);
                                    }
                                    fFloatValue3 = ((Number) fVar2.b()).floatValue();
                                    fFloatValue4 = ((Number) fVar2.a()).floatValue();
                                    if (fFloatValue3 > fFloatValue4) {
                                        fFloatValue3 = fFloatValue4;
                                    }
                                    if (f2 > fFloatValue3) {
                                        eVar.b(androidx.core.view.accessibility.b.f9874j);
                                    }
                                }
                            }
                            if (m1.a(tVar2)) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                            }
                            dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                            if (dVar != null) {
                                eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                            } else {
                                arrayList = new ArrayList();
                                if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                    listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                                    size4 = listJ2.size();
                                    while (i9 < size4) {
                                        tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                        if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                            arrayList.add(tVar3);
                                        }
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                                    if (zH) {
                                        size2 = 1;
                                    } else {
                                        size2 = arrayList.size();
                                    }
                                    if (zH) {
                                        size3 = arrayList.size();
                                    } else {
                                        size3 = 1;
                                    }
                                    eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                                }
                            }
                            com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                            lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                            androidx.compose.ui.semantics.a aVar110 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                            if (lVar != null) {
                                if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                                    z7 = true;
                                } else {
                                    z7 = true;
                                }
                                if (!z7) {
                                    eVar.n("android.widget.HorizontalScrollView");
                                }
                                if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    eVar.y(true);
                                }
                                if (m1.a(tVar2)) {
                                    if (y.q(lVar)) {
                                        eVar.b(androidx.core.view.accessibility.b.f9873i);
                                        if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (z9) {
                                            bVar2 = androidx.core.view.accessibility.b.q;
                                        } else {
                                            bVar2 = androidx.core.view.accessibility.b.o;
                                        }
                                        eVar.b(bVar2);
                                    }
                                    if (y.p(lVar)) {
                                        eVar.b(androidx.core.view.accessibility.b.f9874j);
                                        if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            bVar = androidx.core.view.accessibility.b.o;
                                        } else {
                                            bVar = androidx.core.view.accessibility.b.q;
                                        }
                                        eVar.b(bVar);
                                    }
                                }
                            }
                            lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                            if (lVar2 != null) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            if (Build.VERSION.SDK_INT >= 29) {
                                nVar2 = tVar2.f8248d;
                                androidx.compose.ui.semantics.k kVar10 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                                if (m1.a(tVar2)) {
                                    aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                                    if (aVar7 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                                    }
                                    aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                                    if (aVar8 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                                    }
                                    aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                                    if (aVar9 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                                    }
                                    aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                                    if (aVar10 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                                    }
                                }
                            }
                            eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                            if (m1.a(tVar2)) {
                                aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                                if (aVar4 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                                }
                                aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                                if (aVar5 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                                }
                                aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                                if (aVar6 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                                }
                                a0Var4 = androidx.compose.ui.semantics.m.x;
                                if (p0Var3.c(a0Var4)) {
                                    list2 = (List) nVar.c(a0Var4);
                                    if (list2.size() < a0Var.b) {
                                        defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                        return null;
                                    }
                                    a1Var3 = new androidx.collection.a1(0);
                                    h0VarA = androidx.collection.t0.a();
                                    a1Var4 = a1Var2;
                                    if (a1Var4.f2099a) {
                                        androidx.collection.b1.a(a1Var4);
                                    }
                                    if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                        z5 = z4;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                        a0Var5 = new androidx.collection.a0();
                                        iArr = a0Var.f2098a;
                                        i12 = a0Var.b;
                                        while (i10 < i12) {
                                            a0Var5.a(iArr[i10]);
                                        }
                                        arrayList2 = new ArrayList();
                                        size6 = list2.size();
                                        i13 = 0;
                                        while (i13 < size6) {
                                            fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                            h0Var.getClass();
                                            int i318 = size6;
                                            str4 = fVar.f8220a;
                                            if (h0Var.d(str4) >= 0) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                int iE4 = h0Var.e(str4);
                                                a1Var3.d(iE4, str4);
                                                h0VarA.h(iE4, str4);
                                                a0Var5.e(iE4);
                                                eVar.b(new androidx.core.view.accessibility.b(iE4, str4));
                                            } else {
                                                arrayList2.add(fVar);
                                            }
                                            i13++;
                                            size6 = i318;
                                            h0Var = h0Var;
                                        }
                                        size7 = arrayList2.size();
                                        while (i14 < size7) {
                                            androidx.compose.ui.semantics.f fVar19 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                            int iC7 = a0Var5.c(i14);
                                            String str17 = fVar19.f8220a;
                                            a1Var3.d(iC7, str17);
                                            h0VarA.h(iC7, str17);
                                            eVar.b(new androidx.core.view.accessibility.b(iC7, str17));
                                        }
                                    } else {
                                        size5 = list2.size();
                                        while (i11 < size5) {
                                            androidx.compose.ui.semantics.f fVar110 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                            int iC8 = a0Var.c(i11);
                                            String str18 = fVar110.f8220a;
                                            String str19 = fVar110.f8220a;
                                            a1Var3.d(iC8, str18);
                                            h0VarA.h(iC8, str19);
                                            eVar.b(new androidx.core.view.accessibility.b(iC8, str19));
                                        }
                                    }
                                    yVar.o.d(i7, a1Var3);
                                    a1Var4.d(i7, h0VarA);
                                }
                            }
                            eVar.x(m1.b(tVar2, resources6));
                            iD = yVar.y.d(i7);
                            if (iD != -1) {
                                cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                                if (cVarV2 != null) {
                                    accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                                    uVar = uVar3;
                                } else {
                                    uVar = uVar3;
                                    accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                                }
                                bundle = null;
                                yVar.a(i7, eVar, yVar.A, null);
                            } else {
                                bundle = null;
                                uVar = uVar3;
                            }
                            iD2 = yVar.z.d(i7);
                            if (iD2 != -1) {
                                eVar.E(cVarV);
                                yVar.a(i7, eVar, yVar.B, bundle);
                            }
                            str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                            if (str3 != null) {
                                eVar.n(str3);
                            }
                            eVar2 = eVar;
                        }
                    } else {
                        accessibilityManager = accessibilityManager2;
                    }
                    a1Var2 = a1Var;
                    accessibilityNodeInfoObtain.setPackageName(uVar3.getContext().getPackageName());
                    accessibilityNodeInfoObtain.setImportantForAccessibility(androidx.compose.ui.semantics.o.g(tVar7));
                    if (i3 >= 34) {
                        zA = androidx.compose.foundation.text.input.internal.k.a(accessibilityManager);
                    } else {
                        zA = true;
                    }
                    listJ = androidx.compose.ui.semantics.t.j(4, tVar7);
                    size = listJ.size();
                    z = zA;
                    i4 = 0;
                    i5 = 0;
                    while (true) {
                        accessibilityNodeInfo = eVar.f9883a;
                        if (i5 < size) {
                            break;
                            break;
                        }
                        int i319 = size;
                        tVar5 = (androidx.compose.ui.semantics.t) listJ.get(i5);
                        List list7 = listJ;
                        pVarJ = yVar2.j();
                        int i3110 = i5;
                        i30 = tVar5.f8250f;
                        if (pVarJ.a(i30)) {
                            cVar2 = uVar3.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(tVar5.f8247c);
                            if (i30 != -1) {
                                if (cVar2 != null) {
                                    accessibilityNodeInfoObtain.addChild(cVar2);
                                } else {
                                    uVar2 = (androidx.compose.ui.semantics.u) yVar2.j().b(i30);
                                    if (uVar2 != null) {
                                        zE2 = false;
                                    } else {
                                        zE2 = false;
                                    }
                                    if (z) {
                                        accessibilityNodeInfo.addChild(uVar3, i30);
                                    } else {
                                        accessibilityNodeInfo.addChild(uVar3, i30);
                                    }
                                }
                                zVar.f(i30, i4);
                                i4++;
                            }
                        }
                        i5 = i3110 + 1;
                        listJ = list7;
                        size = i319;
                    }
                    if (i2 == yVar2.f8167h) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        eVar.b(androidx.core.view.accessibility.b.f9872h);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        eVar.b(androidx.core.view.accessibility.b.f9871g);
                    }
                    hVarG = m1.g(tVar7);
                    if (hVarG != null) {
                        fontFamilyResolver = uVar3.getFontFamilyResolver();
                        density = uVar3.getDensity();
                        cVar = yVar2.C;
                        String str110 = hVarG.b;
                        list4 = hVarG.f8469a;
                        spannableString2 = new SpannableString(str110);
                        arrayList4 = hVarG.f8470c;
                        if (arrayList4 != null) {
                            size13 = arrayList4.size();
                            i23 = 0;
                            while (i23 < size13) {
                                int i3111 = size13;
                                androidx.compose.ui.text.f fVar111 = (androidx.compose.ui.text.f) arrayList4.get(i23);
                                ArrayList arrayList9 = arrayList4;
                                androidx.compose.ui.text.s0 s0Var3 = (androidx.compose.ui.text.s0) fVar111.f8400a;
                                i24 = fVar111.b;
                                i25 = fVar111.f8401c;
                                int i3112 = i23;
                                s0VarA = androidx.compose.ui.text.s0.a(s0Var3, 0L, 0L, null, null, 0L, null, 65503);
                                androidx.compose.ui.text.style.n nVar6 = s0VarA.f8633a;
                                oVar = s0VarA.f8641j;
                                androidx.compose.ui.semantics.k kVar11 = kVar;
                                kVar4 = s0VarA.f8644m;
                                androidx.compose.ui.semantics.t tVar10 = tVar7;
                                iVar = s0VarA.f8637f;
                                Resources resources7 = resources;
                                pVar = s0VarA.f8635d;
                                androidx.collection.p0 p0Var6 = p0Var;
                                AccessibilityNodeInfo accessibilityNodeInfo8 = accessibilityNodeInfoObtain;
                                kotlin.jvm.internal.u.b0(spannableString2, nVar6.b(), i24, i25);
                                spannableString4 = spannableString2;
                                kotlin.jvm.internal.u.c0(spannableString4, s0VarA.b, density, i24, i25);
                                tVar4 = s0VarA.f8634c;
                                if (tVar4 == null) {
                                    if (tVar4 == null) {
                                        tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                    }
                                    if (pVar != null) {
                                        i26 = pVar.f8446a;
                                    } else {
                                        i26 = 0;
                                    }
                                    StyleSpan styleSpan4 = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                    i27 = 33;
                                    spannableString4.setSpan(styleSpan4, i24, i25, 33);
                                } else {
                                    if (tVar4 == null) {
                                        tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                    }
                                    if (pVar != null) {
                                        i26 = pVar.f8446a;
                                    } else {
                                        i26 = 0;
                                    }
                                    StyleSpan styleSpan5 = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                    i27 = 33;
                                    spannableString4.setSpan(styleSpan5, i24, i25, 33);
                                }
                                if (iVar == null) {
                                    if (iVar instanceof androidx.compose.ui.text.font.v) {
                                        spannableString4.setSpan(new TypefaceSpan(((androidx.compose.ui.text.font.v) iVar).f8462f), i24, i25, i27);
                                    } else if (Build.VERSION.SDK_INT >= 28) {
                                        qVar = s0VarA.f8636e;
                                        if (qVar != null) {
                                            i29 = qVar.f8447a;
                                        } else {
                                            i29 = Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
                                        }
                                        Object value3 = ((androidx.compose.ui.text.font.k) fontFamilyResolver).b(iVar, androidx.compose.ui.text.font.t.f8453g, 0, i29).getValue();
                                        value3.getClass();
                                        i27 = 33;
                                        spannableString4.setSpan(androidx.compose.foundation.text.contextmenu.internal.z.r((Typeface) value3), i24, i25, 33);
                                    } else {
                                        i27 = 33;
                                    }
                                }
                                if (kVar4 != null) {
                                    i28 = kVar4.f8662a;
                                    if ((i28 | 1) == i28) {
                                        spannableString4.setSpan(new UnderlineSpan(), i24, i25, i27);
                                    }
                                    if ((i28 | 2) == i28) {
                                        spannableString4.setSpan(new StrikethroughSpan(), i24, i25, i27);
                                    }
                                }
                                if (oVar != null) {
                                    spannableString4.setSpan(new ScaleXSpan(oVar.f8666a), i24, i25, i27);
                                }
                                bVar3 = s0VarA.f8642k;
                                if (bVar3 != null) {
                                    spannableString4.setSpan(coil3.network.g.H(bVar3), i24, i25, i27);
                                }
                                j2 = s0VarA.f8643l;
                                if (j2 != 16) {
                                    spannableString4.setSpan(new BackgroundColorSpan(androidx.compose.ui.graphics.i0.o(j2)), i24, i25, i27);
                                }
                                i23 = i3112 + 1;
                                spannableString2 = spannableString4;
                                accessibilityNodeInfo = accessibilityNodeInfo;
                                size13 = i3111;
                                arrayList4 = arrayList9;
                                kVar = kVar11;
                                tVar7 = tVar10;
                                resources = resources7;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo8;
                                p0Var = p0Var6;
                            }
                        }
                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                        tVar = tVar7;
                        kVar2 = kVar;
                        p0Var2 = p0Var;
                        accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                        spannableString3 = spannableString2;
                        resources2 = resources;
                        int length5 = str110.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size12 = list4.size();
                            while (i22 < size12) {
                                Object obj6 = list4.get(i22);
                                fVar5 = (androidx.compose.ui.text.f) obj6;
                                if (!(fVar5.f8400a instanceof androidx.compose.ui.text.e1)) {
                                }
                            }
                        } else {
                            arrayList5 = EmptyList.f87280a;
                        }
                        arrayList5.getClass();
                        size8 = ((Collection) arrayList5).size();
                        while (i16 < size8) {
                            androidx.compose.ui.text.f fVar112 = (androidx.compose.ui.text.f) arrayList5.get(i16);
                            spannableString3.setSpan(coil3.svg.internal.a.V((androidx.compose.ui.text.e1) fVar112.f8400a), fVar112.b, fVar112.f8401c, 33);
                        }
                        int length6 = str110.length();
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size11 = list4.size();
                            while (i21 < size11) {
                                Object obj7 = list4.get(i21);
                                fVar4 = (androidx.compose.ui.text.f) obj7;
                                if (!(fVar4.f8400a instanceof androidx.compose.ui.text.d1)) {
                                }
                            }
                        } else {
                            arrayList6 = EmptyList.f87280a;
                        }
                        arrayList6.getClass();
                        size9 = ((Collection) arrayList6).size();
                        while (i17 < size9) {
                            androidx.compose.ui.text.f fVar113 = (androidx.compose.ui.text.f) arrayList6.get(i17);
                            d1Var = (androidx.compose.ui.text.d1) fVar113.f8400a;
                            int i3113 = fVar113.b;
                            int i3114 = fVar113.f8401c;
                            weakHashMap2 = (WeakHashMap) cVar.b;
                            uRLSpan = weakHashMap2.get(d1Var);
                            if (uRLSpan == null) {
                                uRLSpan = new URLSpan(d1Var.a());
                                weakHashMap2.put(d1Var, uRLSpan);
                            }
                            spannableString3.setSpan((URLSpan) uRLSpan, i3113, i3114, 33);
                        }
                        listA = hVarG.a(str110.length());
                        size10 = listA.size();
                        while (i18 < size10) {
                            fVar3 = (androidx.compose.ui.text.f) listA.get(i18);
                            i19 = fVar3.b;
                            obj = fVar3.f8400a;
                            i20 = fVar3.f8401c;
                            if (i19 != i20) {
                                vVar = (androidx.compose.ui.text.v) obj;
                                if (vVar instanceof androidx.compose.ui.text.u) {
                                    weakHashMap = (WeakHashMap) cVar.f16242d;
                                    gVar = weakHashMap.get(fVar3);
                                    if (gVar == null) {
                                        gVar = new androidx.compose.ui.text.platform.g(vVar);
                                        weakHashMap.put(fVar3, gVar);
                                    }
                                    spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) cVar.f16242d;
                                    gVar = weakHashMap.get(fVar3);
                                    if (gVar == null) {
                                        gVar = new androidx.compose.ui.text.platform.g(vVar);
                                        weakHashMap.put(fVar3, gVar);
                                    }
                                    spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                }
                            }
                        }
                        spannableString = (SpannableString) y.G(spannableString3);
                    } else {
                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                        tVar = tVar7;
                        kVar2 = kVar;
                        p0Var2 = p0Var;
                        accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                        zVar = zVar;
                        resources2 = resources;
                        spannableString = null;
                    }
                    eVar.B(spannableString);
                    a0Var2 = androidx.compose.ui.semantics.w.M;
                    p0Var3 = p0Var2;
                    if (p0Var3.c(a0Var2)) {
                        accessibilityNodeInfo5 = accessibilityNodeInfo3;
                        accessibilityNodeInfo5.setContentInvalid(true);
                        accessibilityNodeInfo4 = accessibilityNodeInfo2;
                        accessibilityNodeInfo4.setError((CharSequence) androidx.compose.ui.semantics.o.e(nVar, a0Var2));
                    } else {
                        accessibilityNodeInfo4 = accessibilityNodeInfo2;
                        accessibilityNodeInfo5 = accessibilityNodeInfo3;
                    }
                    tVar2 = tVar;
                    Resources resources8 = resources2;
                    strF = m1.f(tVar2, resources8);
                    if (Build.VERSION.SDK_INT >= 30) {
                        androidx.core.view.i.c(accessibilityNodeInfo4, strF);
                    } else {
                        accessibilityNodeInfo4.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strF);
                    }
                    eVar.m(m1.e(tVar2));
                    toggleableState = (ToggleableState) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.K);
                    if (toggleableState != null) {
                        if (toggleableState == ToggleableState.On) {
                            accessibilityNodeInfo4.setChecked(true);
                        } else if (toggleableState == ToggleableState.Off) {
                            accessibilityNodeInfo4.setChecked(false);
                        }
                    }
                    bool = (Boolean) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J);
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                        if (kVar2 == null) {
                            kVar3 = kVar2;
                            i6 = 4;
                        } else {
                            kVar3 = kVar2;
                            i6 = 4;
                            if (kVar3.f8227a == 4) {
                                eVar.z(zBooleanValue2);
                            }
                        }
                        accessibilityNodeInfo4.setChecked(zBooleanValue2);
                    } else {
                        kVar3 = kVar2;
                        i6 = 4;
                    }
                    if (nVar.f8242c) {
                        list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                        if (list != null) {
                            str = (String) CollectionsKt.firstOrNull(list);
                        } else {
                            str = null;
                        }
                        eVar.r(str);
                    } else {
                        list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                        if (list != null) {
                            str = (String) CollectionsKt.firstOrNull(list);
                        } else {
                            str = null;
                        }
                        eVar.r(str);
                    }
                    str2 = (String) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.A);
                    if (str2 != null) {
                        tVarL3 = tVar2;
                        while (true) {
                            if (tVarL3 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            nVar3 = tVarL3.f8248d;
                            a0Var7 = androidx.compose.ui.semantics.x.f8267a;
                            if (nVar3.f8241a.c(a0Var7)) {
                                zBooleanValue = ((Boolean) nVar3.c(a0Var7)).booleanValue();
                                break;
                            }
                            tVarL3 = tVarL3.l();
                        }
                        if (zBooleanValue) {
                            accessibilityNodeInfo5.setViewIdResourceName(str2);
                        }
                    }
                    if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8261h)) != null) {
                        eVar.t(true);
                    }
                    if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8262i)) != null) {
                        eVar.C();
                    }
                    i7 = i2;
                    if (i7 != -1) {
                        iD3 = zVar.d(tVar2.f8250f);
                        if (iD3 != -1) {
                            accessibilityNodeInfo5.setDrawingOrder(iD3);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    accessibilityNodeInfo5.setPassword(p0Var3.c(androidx.compose.ui.semantics.w.L));
                    Object objE3 = androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.O);
                    bool2 = Boolean.TRUE;
                    accessibilityNodeInfo5.setEditable(Intrinsics.e(objE3, bool2));
                    num = (Integer) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.P);
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    accessibilityNodeInfo4.setMaxTextLength(iIntValue2);
                    eVar.s(m1.a(tVar2));
                    a0Var3 = androidx.compose.ui.semantics.w.f8265l;
                    accessibilityNodeInfo4.setFocusable(p0Var3.c(a0Var3));
                    if (accessibilityNodeInfo5.isFocusable()) {
                        accessibilityNodeInfo4.setFocused(((Boolean) nVar.c(a0Var3)).booleanValue());
                        if (accessibilityNodeInfo5.isFocused()) {
                            i8 = 2;
                            eVar.a(2);
                            yVar = yVar2;
                            yVar.f8168i = i7;
                        } else {
                            yVar = yVar2;
                            i8 = 2;
                            z2 = true;
                            eVar.a(1);
                        }
                        accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                        if (tVar2.o()) {
                            tVarL2 = tVar2.l();
                            tVarL2.getClass();
                        } else {
                            tVarL2 = tVar2;
                        }
                        if (tVarL2.n().f()) {
                            accessibilityNodeInfo4.setVisibleToUser(false);
                        }
                        hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                        if (hVar != null) {
                            i15 = hVar.f8221a;
                            if (i15 == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (z17) {
                                if (i15 == 1) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                if (!z18) {
                                    i8 = 1;
                                }
                            } else {
                                i8 = 1;
                            }
                            accessibilityNodeInfo5.setLiveRegion(i8);
                        }
                        eVar.o(false);
                        aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                        if (aVar != null) {
                            boolean zE8 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                            if (kVar3 == null) {
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            if (z13) {
                                z14 = true;
                            } else {
                                if (kVar3 == null) {
                                    z16 = false;
                                } else {
                                    z16 = true;
                                }
                                if (z16) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                            }
                            if (z14) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            eVar.o(z15);
                            if (m1.a(tVar2)) {
                                eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                            }
                        }
                        accessibilityNodeInfo4.setLongClickable(false);
                        aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                        if (aVar2 != null) {
                            accessibilityNodeInfo4.setLongClickable(true);
                            if (m1.a(tVar2)) {
                                eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                            }
                        }
                        aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                        if (aVar3 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                        }
                        if (m1.a(tVar2)) {
                            aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                            if (aVar13 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                            }
                            aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                            if (aVar14 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                            }
                            aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                            if (aVar15 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                            }
                            aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                            if (aVar16 != null) {
                                primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                                }
                            }
                        }
                        strK = y.k(tVar2);
                        if (strK != null) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (!z3) {
                            accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                            aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                            if (aVar12 != null) {
                                str5 = aVar12.f8214a;
                            } else {
                                str5 = null;
                            }
                            eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                            eVar.a(256);
                            eVar.a(512);
                            accessibilityNodeInfo4.setMovementGranularities(11);
                            list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                            if (list3 != null) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                    f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                    if (f0VarD != null) {
                                        nVarX = f0VarD.x();
                                        if (nVarX != null) {
                                            zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                        } else {
                                            zE = false;
                                        }
                                        if (zE) {
                                        }
                                    }
                                } else {
                                    f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                    if (f0VarD != null) {
                                        nVarX = f0VarD.x();
                                        if (nVarX != null) {
                                            zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                        } else {
                                            zE = false;
                                        }
                                        if (zE) {
                                        }
                                    }
                                }
                                if (!z12) {
                                    accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                }
                            }
                        }
                        if (Build.VERSION.SDK_INT >= 26) {
                            arrayList3 = new ArrayList();
                            arrayList3.add("androidx.compose.ui.semantics.id");
                            charSequenceH = eVar.h();
                            if (charSequenceH != null) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (!z10) {
                                arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                            }
                            if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                                arrayList3.add("androidx.compose.ui.semantics.testTag");
                            }
                            if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                                arrayList3.add("androidx.compose.ui.semantics.shapeType");
                                arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                                arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                                arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                            }
                            eVar.k(arrayList3);
                        }
                        jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                        if (jVar != null) {
                            f2 = jVar.f8226a;
                            fVar2 = jVar.b;
                            a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                            if (p0Var3.c(a0Var6)) {
                                eVar.n("android.widget.SeekBar");
                            } else {
                                eVar.n("android.widget.ProgressBar");
                            }
                            if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                                accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                            }
                            if (p0Var3.c(a0Var6)) {
                                fFloatValue = ((Number) fVar2.a()).floatValue();
                                fFloatValue2 = ((Number) fVar2.b()).floatValue();
                                if (fFloatValue < fFloatValue2) {
                                    fFloatValue = fFloatValue2;
                                }
                                if (f2 < fFloatValue) {
                                    eVar.b(androidx.core.view.accessibility.b.f9873i);
                                }
                                fFloatValue3 = ((Number) fVar2.b()).floatValue();
                                fFloatValue4 = ((Number) fVar2.a()).floatValue();
                                if (fFloatValue3 > fFloatValue4) {
                                    fFloatValue3 = fFloatValue4;
                                }
                                if (f2 > fFloatValue3) {
                                    eVar.b(androidx.core.view.accessibility.b.f9874j);
                                }
                            }
                        }
                        if (m1.a(tVar2)) {
                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                        }
                        dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                        if (dVar != null) {
                            eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                        } else {
                            arrayList = new ArrayList();
                            if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                                size4 = listJ2.size();
                                while (i9 < size4) {
                                    tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                    if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                        arrayList.add(tVar3);
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                                if (zH) {
                                    size2 = 1;
                                } else {
                                    size2 = arrayList.size();
                                }
                                if (zH) {
                                    size3 = arrayList.size();
                                } else {
                                    size3 = 1;
                                }
                                eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                            }
                        }
                        com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                        lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                        androidx.compose.ui.semantics.a aVar111 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                        if (lVar != null) {
                            if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            if (!z7) {
                                eVar.n("android.widget.HorizontalScrollView");
                            }
                            if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                eVar.y(true);
                            }
                            if (m1.a(tVar2)) {
                                if (y.q(lVar)) {
                                    eVar.b(androidx.core.view.accessibility.b.f9873i);
                                    if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    if (z9) {
                                        bVar2 = androidx.core.view.accessibility.b.q;
                                    } else {
                                        bVar2 = androidx.core.view.accessibility.b.o;
                                    }
                                    eVar.b(bVar2);
                                }
                                if (y.p(lVar)) {
                                    eVar.b(androidx.core.view.accessibility.b.f9874j);
                                    if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        bVar = androidx.core.view.accessibility.b.o;
                                    } else {
                                        bVar = androidx.core.view.accessibility.b.q;
                                    }
                                    eVar.b(bVar);
                                }
                            }
                        }
                        lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                        if (lVar2 != null) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (Build.VERSION.SDK_INT >= 29) {
                            nVar2 = tVar2.f8248d;
                            androidx.compose.ui.semantics.k kVar12 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                            if (m1.a(tVar2)) {
                                aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                                if (aVar7 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                                }
                                aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                                if (aVar8 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                                }
                                aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                                if (aVar9 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                                }
                                aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                                if (aVar10 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                                }
                            }
                        }
                        eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                        if (m1.a(tVar2)) {
                            aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                            if (aVar4 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                            }
                            aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                            if (aVar5 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                            }
                            aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                            if (aVar6 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                            }
                            a0Var4 = androidx.compose.ui.semantics.m.x;
                            if (p0Var3.c(a0Var4)) {
                                list2 = (List) nVar.c(a0Var4);
                                if (list2.size() < a0Var.b) {
                                    defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                    return null;
                                }
                                a1Var3 = new androidx.collection.a1(0);
                                h0VarA = androidx.collection.t0.a();
                                a1Var4 = a1Var2;
                                if (a1Var4.f2099a) {
                                    androidx.collection.b1.a(a1Var4);
                                }
                                if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                    z5 = z4;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                    a0Var5 = new androidx.collection.a0();
                                    iArr = a0Var.f2098a;
                                    i12 = a0Var.b;
                                    while (i10 < i12) {
                                        a0Var5.a(iArr[i10]);
                                    }
                                    arrayList2 = new ArrayList();
                                    size6 = list2.size();
                                    i13 = 0;
                                    while (i13 < size6) {
                                        fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                        h0Var.getClass();
                                        int i3115 = size6;
                                        str4 = fVar.f8220a;
                                        if (h0Var.d(str4) >= 0) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                            int iE5 = h0Var.e(str4);
                                            a1Var3.d(iE5, str4);
                                            h0VarA.h(iE5, str4);
                                            a0Var5.e(iE5);
                                            eVar.b(new androidx.core.view.accessibility.b(iE5, str4));
                                        } else {
                                            arrayList2.add(fVar);
                                        }
                                        i13++;
                                        size6 = i3115;
                                        h0Var = h0Var;
                                    }
                                    size7 = arrayList2.size();
                                    while (i14 < size7) {
                                        androidx.compose.ui.semantics.f fVar114 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                        int iC9 = a0Var5.c(i14);
                                        String str111 = fVar114.f8220a;
                                        a1Var3.d(iC9, str111);
                                        h0VarA.h(iC9, str111);
                                        eVar.b(new androidx.core.view.accessibility.b(iC9, str111));
                                    }
                                } else {
                                    size5 = list2.size();
                                    while (i11 < size5) {
                                        androidx.compose.ui.semantics.f fVar115 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                        int iC10 = a0Var.c(i11);
                                        String str112 = fVar115.f8220a;
                                        String str113 = fVar115.f8220a;
                                        a1Var3.d(iC10, str112);
                                        h0VarA.h(iC10, str113);
                                        eVar.b(new androidx.core.view.accessibility.b(iC10, str113));
                                    }
                                }
                                yVar.o.d(i7, a1Var3);
                                a1Var4.d(i7, h0VarA);
                            }
                        }
                        eVar.x(m1.b(tVar2, resources8));
                        iD = yVar.y.d(i7);
                        if (iD != -1) {
                            cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                            if (cVarV2 != null) {
                                accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                                uVar = uVar3;
                            } else {
                                uVar = uVar3;
                                accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                            }
                            bundle = null;
                            yVar.a(i7, eVar, yVar.A, null);
                        } else {
                            bundle = null;
                            uVar = uVar3;
                        }
                        iD2 = yVar.z.d(i7);
                        if (iD2 != -1) {
                            eVar.E(cVarV);
                            yVar.a(i7, eVar, yVar.B, bundle);
                        }
                        str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                        if (str3 != null) {
                            eVar.n(str3);
                        }
                        eVar2 = eVar;
                    } else {
                        yVar = yVar2;
                        i8 = 2;
                    }
                    z2 = true;
                    accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                    if (tVar2.o()) {
                        tVarL2 = tVar2.l();
                        tVarL2.getClass();
                    } else {
                        tVarL2 = tVar2;
                    }
                    if (tVarL2.n().f()) {
                        accessibilityNodeInfo4.setVisibleToUser(false);
                    }
                    hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                    if (hVar != null) {
                        i15 = hVar.f8221a;
                        if (i15 == 0) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            if (i15 == 1) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (!z18) {
                                i8 = 1;
                            }
                        } else {
                            i8 = 1;
                        }
                        accessibilityNodeInfo5.setLiveRegion(i8);
                    }
                    eVar.o(false);
                    aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                    if (aVar != null) {
                        boolean zE9 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                        if (kVar3 == null) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (z13) {
                            z14 = true;
                        } else {
                            if (kVar3 == null) {
                                z16 = false;
                            } else {
                                z16 = true;
                            }
                            if (z16) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        }
                        if (z14) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        eVar.o(z15);
                        if (m1.a(tVar2)) {
                            eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                        }
                    }
                    accessibilityNodeInfo4.setLongClickable(false);
                    aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                    if (aVar2 != null) {
                        accessibilityNodeInfo4.setLongClickable(true);
                        if (m1.a(tVar2)) {
                            eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                        }
                    }
                    aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                    if (aVar3 != null) {
                        eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                    }
                    if (m1.a(tVar2)) {
                        aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                        if (aVar13 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                        }
                        aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                        if (aVar14 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                        }
                        aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                        if (aVar15 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                        }
                        aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                        if (aVar16 != null) {
                            primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                            }
                        }
                    }
                    strK = y.k(tVar2);
                    if (strK != null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                        aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                        if (aVar12 != null) {
                            str5 = aVar12.f8214a;
                        } else {
                            str5 = null;
                        }
                        eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                        eVar.a(256);
                        eVar.a(512);
                        accessibilityNodeInfo4.setMovementGranularities(11);
                        list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                        if (list3 != null) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                if (f0VarD != null) {
                                    nVarX = f0VarD.x();
                                    if (nVarX != null) {
                                        zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                    } else {
                                        zE = false;
                                    }
                                    if (zE) {
                                    }
                                }
                            } else {
                                f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                if (f0VarD != null) {
                                    nVarX = f0VarD.x();
                                    if (nVarX != null) {
                                        zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                    } else {
                                        zE = false;
                                    }
                                    if (zE) {
                                    }
                                }
                            }
                            if (!z12) {
                                accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                            }
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        arrayList3 = new ArrayList();
                        arrayList3.add("androidx.compose.ui.semantics.id");
                        charSequenceH = eVar.h();
                        if (charSequenceH != null) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (!z10) {
                            arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                            arrayList3.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                            arrayList3.add("androidx.compose.ui.semantics.shapeType");
                            arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        eVar.k(arrayList3);
                    }
                    jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                    if (jVar != null) {
                        f2 = jVar.f8226a;
                        fVar2 = jVar.b;
                        a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                        if (p0Var3.c(a0Var6)) {
                            eVar.n("android.widget.SeekBar");
                        } else {
                            eVar.n("android.widget.ProgressBar");
                        }
                        if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                            accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                        }
                        if (p0Var3.c(a0Var6)) {
                            fFloatValue = ((Number) fVar2.a()).floatValue();
                            fFloatValue2 = ((Number) fVar2.b()).floatValue();
                            if (fFloatValue < fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f2 < fFloatValue) {
                                eVar.b(androidx.core.view.accessibility.b.f9873i);
                            }
                            fFloatValue3 = ((Number) fVar2.b()).floatValue();
                            fFloatValue4 = ((Number) fVar2.a()).floatValue();
                            if (fFloatValue3 > fFloatValue4) {
                                fFloatValue3 = fFloatValue4;
                            }
                            if (f2 > fFloatValue3) {
                                eVar.b(androidx.core.view.accessibility.b.f9874j);
                            }
                        }
                    }
                    if (m1.a(tVar2)) {
                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                    }
                    dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                    if (dVar != null) {
                        eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                    } else {
                        arrayList = new ArrayList();
                        if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                            listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                            size4 = listJ2.size();
                            while (i9 < size4) {
                                tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                    arrayList.add(tVar3);
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                            if (zH) {
                                size2 = 1;
                            } else {
                                size2 = arrayList.size();
                            }
                            if (zH) {
                                size3 = arrayList.size();
                            } else {
                                size3 = 1;
                            }
                            eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                        }
                    }
                    com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                    lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                    androidx.compose.ui.semantics.a aVar112 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                    if (lVar != null) {
                        if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (!z7) {
                            eVar.n("android.widget.HorizontalScrollView");
                        }
                        if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            eVar.y(true);
                        }
                        if (m1.a(tVar2)) {
                            if (y.q(lVar)) {
                                eVar.b(androidx.core.view.accessibility.b.f9873i);
                                if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (z9) {
                                    bVar2 = androidx.core.view.accessibility.b.q;
                                } else {
                                    bVar2 = androidx.core.view.accessibility.b.o;
                                }
                                eVar.b(bVar2);
                            }
                            if (y.p(lVar)) {
                                eVar.b(androidx.core.view.accessibility.b.f9874j);
                                if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    bVar = androidx.core.view.accessibility.b.o;
                                } else {
                                    bVar = androidx.core.view.accessibility.b.q;
                                }
                                eVar.b(bVar);
                            }
                        }
                    }
                    lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                    if (lVar2 != null) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        nVar2 = tVar2.f8248d;
                        androidx.compose.ui.semantics.k kVar13 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                        if (m1.a(tVar2)) {
                            aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                            if (aVar7 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                            }
                            aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                            if (aVar8 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                            }
                            aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                            if (aVar9 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                            }
                            aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                            if (aVar10 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                            }
                        }
                    }
                    eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                    if (m1.a(tVar2)) {
                        aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                        if (aVar4 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                        }
                        aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                        if (aVar5 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                        }
                        aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                        if (aVar6 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                        }
                        a0Var4 = androidx.compose.ui.semantics.m.x;
                        if (p0Var3.c(a0Var4)) {
                            list2 = (List) nVar.c(a0Var4);
                            if (list2.size() < a0Var.b) {
                                defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                return null;
                            }
                            a1Var3 = new androidx.collection.a1(0);
                            h0VarA = androidx.collection.t0.a();
                            a1Var4 = a1Var2;
                            if (a1Var4.f2099a) {
                                androidx.collection.b1.a(a1Var4);
                            }
                            if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                z5 = z4;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                a0Var5 = new androidx.collection.a0();
                                iArr = a0Var.f2098a;
                                i12 = a0Var.b;
                                while (i10 < i12) {
                                    a0Var5.a(iArr[i10]);
                                }
                                arrayList2 = new ArrayList();
                                size6 = list2.size();
                                i13 = 0;
                                while (i13 < size6) {
                                    fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                    h0Var.getClass();
                                    int i3116 = size6;
                                    str4 = fVar.f8220a;
                                    if (h0Var.d(str4) >= 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        int iE6 = h0Var.e(str4);
                                        a1Var3.d(iE6, str4);
                                        h0VarA.h(iE6, str4);
                                        a0Var5.e(iE6);
                                        eVar.b(new androidx.core.view.accessibility.b(iE6, str4));
                                    } else {
                                        arrayList2.add(fVar);
                                    }
                                    i13++;
                                    size6 = i3116;
                                    h0Var = h0Var;
                                }
                                size7 = arrayList2.size();
                                while (i14 < size7) {
                                    androidx.compose.ui.semantics.f fVar116 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                    int iC11 = a0Var5.c(i14);
                                    String str114 = fVar116.f8220a;
                                    a1Var3.d(iC11, str114);
                                    h0VarA.h(iC11, str114);
                                    eVar.b(new androidx.core.view.accessibility.b(iC11, str114));
                                }
                            } else {
                                size5 = list2.size();
                                while (i11 < size5) {
                                    androidx.compose.ui.semantics.f fVar117 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                    int iC12 = a0Var.c(i11);
                                    String str115 = fVar117.f8220a;
                                    String str116 = fVar117.f8220a;
                                    a1Var3.d(iC12, str115);
                                    h0VarA.h(iC12, str116);
                                    eVar.b(new androidx.core.view.accessibility.b(iC12, str116));
                                }
                            }
                            yVar.o.d(i7, a1Var3);
                            a1Var4.d(i7, h0VarA);
                        }
                    }
                    eVar.x(m1.b(tVar2, resources8));
                    iD = yVar.y.d(i7);
                    if (iD != -1) {
                        cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                        if (cVarV2 != null) {
                            accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                            uVar = uVar3;
                        } else {
                            uVar = uVar3;
                            accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                        }
                        bundle = null;
                        yVar.a(i7, eVar, yVar.A, null);
                    } else {
                        bundle = null;
                        uVar = uVar3;
                    }
                    iD2 = yVar.z.d(i7);
                    if (iD2 != -1) {
                        eVar.E(cVarV);
                        yVar.a(i7, eVar, yVar.B, bundle);
                    }
                    str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                    if (str3 != null) {
                        eVar.n(str3);
                    }
                    eVar2 = eVar;
                } else if (Build.VERSION.SDK_INT >= 34 ? androidx.compose.foundation.text.input.internal.k.a(accessibilityManager2) : true) {
                    accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    eVar = new androidx.core.view.accessibility.e(accessibilityNodeInfoObtain);
                    i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        androidx.core.view.accessibility.c.f(accessibilityNodeInfoObtain, zE3);
                    } else {
                        eVar.l(64, zE3);
                    }
                    if (i2 == -1) {
                        parentForAccessibility = uVar3.getParentForAccessibility();
                        if (parentForAccessibility instanceof View) {
                            view = (View) parentForAccessibility;
                        } else {
                            view = null;
                        }
                        eVar.b = -1;
                        accessibilityNodeInfoObtain.setParent(view);
                    } else {
                        tVarL = tVar7.l();
                        if (tVarL != null) {
                            numValueOf = Integer.valueOf(tVarL.f8250f);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            androidx.compose.ui.internal.a.d("semanticsNode " + i2 + " has null parent");
                            androidx.work.impl.model.p.e();
                            return null;
                        }
                        iIntValue = numValueOf.intValue();
                        if (iIntValue == uVar3.getSemanticsOwner().a().f8250f) {
                            iIntValue = -1;
                        }
                        eVar.b = iIntValue;
                        accessibilityNodeInfoObtain.setParent(uVar3, iIntValue);
                    }
                    eVar.f9884c = i2;
                    accessibilityNodeInfoObtain.setSource(uVar3, i2);
                    accessibilityNodeInfoObtain.setBoundsInScreen(yVar2.b(uVar4));
                    a0Var = y.K;
                    zVar = yVar2.G;
                    a1Var = yVar2.p;
                    resources = uVar3.getContext().getResources();
                    eVar.n("android.view.View");
                    nVar = tVar7.f8248d;
                    p0Var = nVar.f8241a;
                    if (p0Var.c(androidx.compose.ui.semantics.w.G)) {
                        eVar.n("android.widget.EditText");
                    }
                    if (p0Var.c(androidx.compose.ui.semantics.w.C)) {
                        eVar.n("android.widget.TextView");
                    }
                    kVar = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.z);
                    if (kVar != null) {
                        i31 = kVar.f8227a;
                        if (tVar7.o()) {
                            accessibilityManager = accessibilityManager2;
                            i32 = 4;
                        } else {
                            accessibilityManager = accessibilityManager2;
                            i32 = 4;
                            if (androidx.compose.ui.semantics.t.j(4, tVar7).isEmpty()) {
                            }
                            accessibilityNodeInfoObtain.setPackageName(uVar3.getContext().getPackageName());
                            accessibilityNodeInfoObtain.setImportantForAccessibility(androidx.compose.ui.semantics.o.g(tVar7));
                            if (i3 >= 34) {
                                zA = androidx.compose.foundation.text.input.internal.k.a(accessibilityManager);
                            } else {
                                zA = true;
                            }
                            listJ = androidx.compose.ui.semantics.t.j(4, tVar7);
                            size = listJ.size();
                            z = zA;
                            i4 = 0;
                            i5 = 0;
                            while (true) {
                                accessibilityNodeInfo = eVar.f9883a;
                                if (i5 < size) {
                                    break;
                                    break;
                                }
                                int i3117 = size;
                                tVar5 = (androidx.compose.ui.semantics.t) listJ.get(i5);
                                List list8 = listJ;
                                pVarJ = yVar2.j();
                                int i3118 = i5;
                                i30 = tVar5.f8250f;
                                if (pVarJ.a(i30)) {
                                    cVar2 = uVar3.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(tVar5.f8247c);
                                    if (i30 != -1) {
                                        if (cVar2 != null) {
                                            accessibilityNodeInfoObtain.addChild(cVar2);
                                        } else {
                                            uVar2 = (androidx.compose.ui.semantics.u) yVar2.j().b(i30);
                                            if (uVar2 != null) {
                                                zE2 = false;
                                            } else {
                                                zE2 = false;
                                            }
                                            if (z) {
                                                accessibilityNodeInfo.addChild(uVar3, i30);
                                            } else {
                                                accessibilityNodeInfo.addChild(uVar3, i30);
                                            }
                                        }
                                        zVar.f(i30, i4);
                                        i4++;
                                    }
                                }
                                i5 = i3118 + 1;
                                listJ = list8;
                                size = i3117;
                            }
                            if (i2 == yVar2.f8167h) {
                                accessibilityNodeInfo.setAccessibilityFocused(true);
                                eVar.b(androidx.core.view.accessibility.b.f9872h);
                            } else {
                                accessibilityNodeInfo.setAccessibilityFocused(false);
                                eVar.b(androidx.core.view.accessibility.b.f9871g);
                            }
                            hVarG = m1.g(tVar7);
                            if (hVarG != null) {
                                fontFamilyResolver = uVar3.getFontFamilyResolver();
                                density = uVar3.getDensity();
                                cVar = yVar2.C;
                                String str117 = hVarG.b;
                                list4 = hVarG.f8469a;
                                spannableString2 = new SpannableString(str117);
                                arrayList4 = hVarG.f8470c;
                                if (arrayList4 != null) {
                                    size13 = arrayList4.size();
                                    i23 = 0;
                                    while (i23 < size13) {
                                        int i3119 = size13;
                                        androidx.compose.ui.text.f fVar118 = (androidx.compose.ui.text.f) arrayList4.get(i23);
                                        ArrayList arrayList10 = arrayList4;
                                        androidx.compose.ui.text.s0 s0Var4 = (androidx.compose.ui.text.s0) fVar118.f8400a;
                                        i24 = fVar118.b;
                                        i25 = fVar118.f8401c;
                                        int i31110 = i23;
                                        s0VarA = androidx.compose.ui.text.s0.a(s0Var4, 0L, 0L, null, null, 0L, null, 65503);
                                        androidx.compose.ui.text.style.n nVar7 = s0VarA.f8633a;
                                        oVar = s0VarA.f8641j;
                                        androidx.compose.ui.semantics.k kVar14 = kVar;
                                        kVar4 = s0VarA.f8644m;
                                        androidx.compose.ui.semantics.t tVar11 = tVar7;
                                        iVar = s0VarA.f8637f;
                                        Resources resources9 = resources;
                                        pVar = s0VarA.f8635d;
                                        androidx.collection.p0 p0Var7 = p0Var;
                                        AccessibilityNodeInfo accessibilityNodeInfo9 = accessibilityNodeInfoObtain;
                                        kotlin.jvm.internal.u.b0(spannableString2, nVar7.b(), i24, i25);
                                        spannableString4 = spannableString2;
                                        kotlin.jvm.internal.u.c0(spannableString4, s0VarA.b, density, i24, i25);
                                        tVar4 = s0VarA.f8634c;
                                        if (tVar4 == null) {
                                            if (tVar4 == null) {
                                                tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                            }
                                            if (pVar != null) {
                                                i26 = pVar.f8446a;
                                            } else {
                                                i26 = 0;
                                            }
                                            StyleSpan styleSpan6 = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                            i27 = 33;
                                            spannableString4.setSpan(styleSpan6, i24, i25, 33);
                                        } else {
                                            if (tVar4 == null) {
                                                tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                            }
                                            if (pVar != null) {
                                                i26 = pVar.f8446a;
                                            } else {
                                                i26 = 0;
                                            }
                                            StyleSpan styleSpan7 = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                            i27 = 33;
                                            spannableString4.setSpan(styleSpan7, i24, i25, 33);
                                        }
                                        if (iVar == null) {
                                            if (iVar instanceof androidx.compose.ui.text.font.v) {
                                                spannableString4.setSpan(new TypefaceSpan(((androidx.compose.ui.text.font.v) iVar).f8462f), i24, i25, i27);
                                            } else if (Build.VERSION.SDK_INT >= 28) {
                                                qVar = s0VarA.f8636e;
                                                if (qVar != null) {
                                                    i29 = qVar.f8447a;
                                                } else {
                                                    i29 = Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
                                                }
                                                Object value4 = ((androidx.compose.ui.text.font.k) fontFamilyResolver).b(iVar, androidx.compose.ui.text.font.t.f8453g, 0, i29).getValue();
                                                value4.getClass();
                                                i27 = 33;
                                                spannableString4.setSpan(androidx.compose.foundation.text.contextmenu.internal.z.r((Typeface) value4), i24, i25, 33);
                                            } else {
                                                i27 = 33;
                                            }
                                        }
                                        if (kVar4 != null) {
                                            i28 = kVar4.f8662a;
                                            if ((i28 | 1) == i28) {
                                                spannableString4.setSpan(new UnderlineSpan(), i24, i25, i27);
                                            }
                                            if ((i28 | 2) == i28) {
                                                spannableString4.setSpan(new StrikethroughSpan(), i24, i25, i27);
                                            }
                                        }
                                        if (oVar != null) {
                                            spannableString4.setSpan(new ScaleXSpan(oVar.f8666a), i24, i25, i27);
                                        }
                                        bVar3 = s0VarA.f8642k;
                                        if (bVar3 != null) {
                                            spannableString4.setSpan(coil3.network.g.H(bVar3), i24, i25, i27);
                                        }
                                        j2 = s0VarA.f8643l;
                                        if (j2 != 16) {
                                            spannableString4.setSpan(new BackgroundColorSpan(androidx.compose.ui.graphics.i0.o(j2)), i24, i25, i27);
                                        }
                                        i23 = i31110 + 1;
                                        spannableString2 = spannableString4;
                                        accessibilityNodeInfo = accessibilityNodeInfo;
                                        size13 = i3119;
                                        arrayList4 = arrayList10;
                                        kVar = kVar14;
                                        tVar7 = tVar11;
                                        resources = resources9;
                                        accessibilityNodeInfoObtain = accessibilityNodeInfo9;
                                        p0Var = p0Var7;
                                    }
                                }
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                tVar = tVar7;
                                kVar2 = kVar;
                                p0Var2 = p0Var;
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                                spannableString3 = spannableString2;
                                resources2 = resources;
                                int length7 = str117.length();
                                if (list4 != null) {
                                    arrayList5 = new ArrayList(list4.size());
                                    size12 = list4.size();
                                    for (i22 = 0; i22 < size12; i22++) {
                                        Object obj8 = list4.get(i22);
                                        fVar5 = (androidx.compose.ui.text.f) obj8;
                                        if (!(fVar5.f8400a instanceof androidx.compose.ui.text.e1)) {
                                        }
                                    }
                                } else {
                                    arrayList5 = EmptyList.f87280a;
                                }
                                arrayList5.getClass();
                                size8 = ((Collection) arrayList5).size();
                                for (i16 = 0; i16 < size8; i16++) {
                                    androidx.compose.ui.text.f fVar119 = (androidx.compose.ui.text.f) arrayList5.get(i16);
                                    spannableString3.setSpan(coil3.svg.internal.a.V((androidx.compose.ui.text.e1) fVar119.f8400a), fVar119.b, fVar119.f8401c, 33);
                                }
                                int length8 = str117.length();
                                if (list4 != null) {
                                    arrayList6 = new ArrayList(list4.size());
                                    size11 = list4.size();
                                    for (i21 = 0; i21 < size11; i21++) {
                                        Object obj9 = list4.get(i21);
                                        fVar4 = (androidx.compose.ui.text.f) obj9;
                                        if (!(fVar4.f8400a instanceof androidx.compose.ui.text.d1)) {
                                        }
                                    }
                                } else {
                                    arrayList6 = EmptyList.f87280a;
                                }
                                arrayList6.getClass();
                                size9 = ((Collection) arrayList6).size();
                                for (i17 = 0; i17 < size9; i17++) {
                                    androidx.compose.ui.text.f fVar1110 = (androidx.compose.ui.text.f) arrayList6.get(i17);
                                    d1Var = (androidx.compose.ui.text.d1) fVar1110.f8400a;
                                    int i31111 = fVar1110.b;
                                    int i31112 = fVar1110.f8401c;
                                    weakHashMap2 = (WeakHashMap) cVar.b;
                                    uRLSpan = weakHashMap2.get(d1Var);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(d1Var.a());
                                        weakHashMap2.put(d1Var, uRLSpan);
                                    }
                                    spannableString3.setSpan((URLSpan) uRLSpan, i31111, i31112, 33);
                                }
                                listA = hVarG.a(str117.length());
                                size10 = listA.size();
                                for (i18 = 0; i18 < size10; i18++) {
                                    fVar3 = (androidx.compose.ui.text.f) listA.get(i18);
                                    i19 = fVar3.b;
                                    obj = fVar3.f8400a;
                                    i20 = fVar3.f8401c;
                                    if (i19 != i20) {
                                        vVar = (androidx.compose.ui.text.v) obj;
                                        if (vVar instanceof androidx.compose.ui.text.u) {
                                            weakHashMap = (WeakHashMap) cVar.f16242d;
                                            gVar = weakHashMap.get(fVar3);
                                            if (gVar == null) {
                                                gVar = new androidx.compose.ui.text.platform.g(vVar);
                                                weakHashMap.put(fVar3, gVar);
                                            }
                                            spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                        } else {
                                            weakHashMap = (WeakHashMap) cVar.f16242d;
                                            gVar = weakHashMap.get(fVar3);
                                            if (gVar == null) {
                                                gVar = new androidx.compose.ui.text.platform.g(vVar);
                                                weakHashMap.put(fVar3, gVar);
                                            }
                                            spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                        }
                                    }
                                }
                                spannableString = (SpannableString) y.G(spannableString3);
                            } else {
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                tVar = tVar7;
                                kVar2 = kVar;
                                p0Var2 = p0Var;
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                                zVar = zVar;
                                resources2 = resources;
                                spannableString = null;
                            }
                            eVar.B(spannableString);
                            a0Var2 = androidx.compose.ui.semantics.w.M;
                            p0Var3 = p0Var2;
                            if (p0Var3.c(a0Var2)) {
                                accessibilityNodeInfo5 = accessibilityNodeInfo3;
                                accessibilityNodeInfo5.setContentInvalid(true);
                                accessibilityNodeInfo4 = accessibilityNodeInfo2;
                                accessibilityNodeInfo4.setError((CharSequence) androidx.compose.ui.semantics.o.e(nVar, a0Var2));
                            } else {
                                accessibilityNodeInfo4 = accessibilityNodeInfo2;
                                accessibilityNodeInfo5 = accessibilityNodeInfo3;
                            }
                            tVar2 = tVar;
                            Resources resources10 = resources2;
                            strF = m1.f(tVar2, resources10);
                            if (Build.VERSION.SDK_INT >= 30) {
                                androidx.core.view.i.c(accessibilityNodeInfo4, strF);
                            } else {
                                accessibilityNodeInfo4.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strF);
                            }
                            eVar.m(m1.e(tVar2));
                            toggleableState = (ToggleableState) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.K);
                            if (toggleableState != null) {
                                if (toggleableState == ToggleableState.On) {
                                    accessibilityNodeInfo4.setChecked(true);
                                } else if (toggleableState == ToggleableState.Off) {
                                    accessibilityNodeInfo4.setChecked(false);
                                }
                            }
                            bool = (Boolean) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J);
                            if (bool != null) {
                                zBooleanValue2 = bool.booleanValue();
                                if (kVar2 == null) {
                                    kVar3 = kVar2;
                                    i6 = 4;
                                } else {
                                    kVar3 = kVar2;
                                    i6 = 4;
                                    if (kVar3.f8227a == 4) {
                                        eVar.z(zBooleanValue2);
                                    }
                                }
                                accessibilityNodeInfo4.setChecked(zBooleanValue2);
                            } else {
                                kVar3 = kVar2;
                                i6 = 4;
                            }
                            if (nVar.f8242c) {
                                list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list != null) {
                                    str = (String) CollectionsKt.firstOrNull(list);
                                } else {
                                    str = null;
                                }
                                eVar.r(str);
                            } else {
                                list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list != null) {
                                    str = (String) CollectionsKt.firstOrNull(list);
                                } else {
                                    str = null;
                                }
                                eVar.r(str);
                            }
                            str2 = (String) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.A);
                            if (str2 != null) {
                                tVarL3 = tVar2;
                                while (true) {
                                    if (tVarL3 != null) {
                                        zBooleanValue = false;
                                        break;
                                    }
                                    nVar3 = tVarL3.f8248d;
                                    a0Var7 = androidx.compose.ui.semantics.x.f8267a;
                                    if (nVar3.f8241a.c(a0Var7)) {
                                        zBooleanValue = ((Boolean) nVar3.c(a0Var7)).booleanValue();
                                        break;
                                    }
                                    tVarL3 = tVarL3.l();
                                }
                                if (zBooleanValue) {
                                    accessibilityNodeInfo5.setViewIdResourceName(str2);
                                }
                            }
                            if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8261h)) != null) {
                                eVar.t(true);
                            }
                            if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8262i)) != null) {
                                eVar.C();
                            }
                            i7 = i2;
                            if (i7 != -1) {
                                iD3 = zVar.d(tVar2.f8250f);
                                if (iD3 != -1) {
                                    accessibilityNodeInfo5.setDrawingOrder(iD3);
                                } else {
                                    Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                                }
                            }
                            accessibilityNodeInfo5.setPassword(p0Var3.c(androidx.compose.ui.semantics.w.L));
                            Object objE4 = androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.O);
                            bool2 = Boolean.TRUE;
                            accessibilityNodeInfo5.setEditable(Intrinsics.e(objE4, bool2));
                            num = (Integer) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.P);
                            if (num != null) {
                                iIntValue2 = num.intValue();
                            } else {
                                iIntValue2 = -1;
                            }
                            accessibilityNodeInfo4.setMaxTextLength(iIntValue2);
                            eVar.s(m1.a(tVar2));
                            a0Var3 = androidx.compose.ui.semantics.w.f8265l;
                            accessibilityNodeInfo4.setFocusable(p0Var3.c(a0Var3));
                            if (accessibilityNodeInfo5.isFocusable()) {
                                accessibilityNodeInfo4.setFocused(((Boolean) nVar.c(a0Var3)).booleanValue());
                                if (accessibilityNodeInfo5.isFocused()) {
                                    i8 = 2;
                                    eVar.a(2);
                                    yVar = yVar2;
                                    yVar.f8168i = i7;
                                } else {
                                    yVar = yVar2;
                                    i8 = 2;
                                    z2 = true;
                                    eVar.a(1);
                                }
                                accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                                if (tVar2.o()) {
                                    tVarL2 = tVar2.l();
                                    tVarL2.getClass();
                                } else {
                                    tVarL2 = tVar2;
                                }
                                if (tVarL2.n().f()) {
                                    accessibilityNodeInfo4.setVisibleToUser(false);
                                }
                                hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                                if (hVar != null) {
                                    i15 = hVar.f8221a;
                                    if (i15 == 0) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    if (z17) {
                                        i8 = 1;
                                    } else {
                                        if (i15 == 1) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        if (!z18) {
                                            i8 = 1;
                                        }
                                    }
                                    accessibilityNodeInfo5.setLiveRegion(i8);
                                }
                                eVar.o(false);
                                aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                                if (aVar != null) {
                                    boolean zE10 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                                    if (kVar3 == null) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (z13) {
                                        z14 = true;
                                    } else {
                                        if (kVar3 == null) {
                                            z16 = false;
                                        } else {
                                            z16 = true;
                                        }
                                        if (z16) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                    }
                                    if (z14) {
                                        z15 = true;
                                    } else {
                                        z15 = true;
                                    }
                                    eVar.o(z15);
                                    if (m1.a(tVar2)) {
                                        eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                                    }
                                }
                                accessibilityNodeInfo4.setLongClickable(false);
                                aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                                if (aVar2 != null) {
                                    accessibilityNodeInfo4.setLongClickable(true);
                                    if (m1.a(tVar2)) {
                                        eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                                    }
                                }
                                aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                                if (aVar3 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                                }
                                if (m1.a(tVar2)) {
                                    aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                                    if (aVar13 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                                    }
                                    aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                                    if (aVar14 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                                    }
                                    aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                                    if (aVar15 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                                    }
                                    aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                                    if (aVar16 != null) {
                                        primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                                        if (primaryClipDescription != null) {
                                            zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                        } else {
                                            zHasMimeType = false;
                                        }
                                        if (zHasMimeType) {
                                            eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                                        }
                                    }
                                }
                                strK = y.k(tVar2);
                                if (strK != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                                    aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                                    if (aVar12 != null) {
                                        str5 = aVar12.f8214a;
                                    } else {
                                        str5 = null;
                                    }
                                    eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                                    eVar.a(256);
                                    eVar.a(512);
                                    accessibilityNodeInfo4.setMovementGranularities(11);
                                    list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                    if (list3 != null) {
                                        z11 = true;
                                    } else {
                                        z11 = true;
                                    }
                                    if (z11) {
                                        if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                            f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                            if (f0VarD != null) {
                                                nVarX = f0VarD.x();
                                                if (nVarX != null) {
                                                    zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                                } else {
                                                    zE = false;
                                                }
                                                if (zE) {
                                                }
                                            }
                                        } else {
                                            f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                            if (f0VarD != null) {
                                                nVarX = f0VarD.x();
                                                if (nVarX != null) {
                                                    zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                                } else {
                                                    zE = false;
                                                }
                                                if (zE) {
                                                }
                                            }
                                        }
                                        if (!z12) {
                                            accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                        }
                                    }
                                }
                                if (Build.VERSION.SDK_INT >= 26) {
                                    arrayList3 = new ArrayList();
                                    arrayList3.add("androidx.compose.ui.semantics.id");
                                    charSequenceH = eVar.h();
                                    if (charSequenceH != null) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                    }
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                                        arrayList3.add("androidx.compose.ui.semantics.testTag");
                                    }
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                                        arrayList3.add("androidx.compose.ui.semantics.shapeType");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                                    }
                                    eVar.k(arrayList3);
                                }
                                jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                                if (jVar != null) {
                                    f2 = jVar.f8226a;
                                    fVar2 = jVar.b;
                                    a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                                    if (p0Var3.c(a0Var6)) {
                                        eVar.n("android.widget.SeekBar");
                                    } else {
                                        eVar.n("android.widget.ProgressBar");
                                    }
                                    if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                                        accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                                    }
                                    if (p0Var3.c(a0Var6)) {
                                        fFloatValue = ((Number) fVar2.a()).floatValue();
                                        fFloatValue2 = ((Number) fVar2.b()).floatValue();
                                        if (fFloatValue < fFloatValue2) {
                                            fFloatValue = fFloatValue2;
                                        }
                                        if (f2 < fFloatValue) {
                                            eVar.b(androidx.core.view.accessibility.b.f9873i);
                                        }
                                        fFloatValue3 = ((Number) fVar2.b()).floatValue();
                                        fFloatValue4 = ((Number) fVar2.a()).floatValue();
                                        if (fFloatValue3 > fFloatValue4) {
                                            fFloatValue3 = fFloatValue4;
                                        }
                                        if (f2 > fFloatValue3) {
                                            eVar.b(androidx.core.view.accessibility.b.f9874j);
                                        }
                                    }
                                }
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                                }
                                dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                                if (dVar != null) {
                                    eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                                } else {
                                    arrayList = new ArrayList();
                                    if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                        listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                                        size4 = listJ2.size();
                                        for (i9 = 0; i9 < size4; i9++) {
                                            tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                            if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                                arrayList.add(tVar3);
                                            }
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                                        if (zH) {
                                            size2 = 1;
                                        } else {
                                            size2 = arrayList.size();
                                        }
                                        if (zH) {
                                            size3 = arrayList.size();
                                        } else {
                                            size3 = 1;
                                        }
                                        eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                                    }
                                }
                                com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                                lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                                androidx.compose.ui.semantics.a aVar113 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                                if (lVar != null) {
                                    if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                                        z7 = true;
                                    } else {
                                        z7 = true;
                                    }
                                    if (!z7) {
                                        eVar.n("android.widget.HorizontalScrollView");
                                    }
                                    if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        eVar.y(true);
                                    }
                                    if (m1.a(tVar2)) {
                                        if (y.q(lVar)) {
                                            eVar.b(androidx.core.view.accessibility.b.f9873i);
                                            if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            if (z9) {
                                                bVar2 = androidx.core.view.accessibility.b.o;
                                            } else {
                                                bVar2 = androidx.core.view.accessibility.b.q;
                                            }
                                            eVar.b(bVar2);
                                        }
                                        if (y.p(lVar)) {
                                            eVar.b(androidx.core.view.accessibility.b.f9874j);
                                            if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            if (z8) {
                                                bVar = androidx.core.view.accessibility.b.q;
                                            } else {
                                                bVar = androidx.core.view.accessibility.b.o;
                                            }
                                            eVar.b(bVar);
                                        }
                                    }
                                }
                                lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                                if (lVar2 != null) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                if (Build.VERSION.SDK_INT >= 29) {
                                    nVar2 = tVar2.f8248d;
                                    androidx.compose.ui.semantics.k kVar15 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                                    if (m1.a(tVar2)) {
                                        aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                                        if (aVar7 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                                        }
                                        aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                                        if (aVar8 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                                        }
                                        aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                                        if (aVar9 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                                        }
                                        aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                                        if (aVar10 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                                        }
                                    }
                                }
                                eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                                if (m1.a(tVar2)) {
                                    aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                                    if (aVar4 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                                    }
                                    aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                                    if (aVar5 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                                    }
                                    aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                                    if (aVar6 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                                    }
                                    a0Var4 = androidx.compose.ui.semantics.m.x;
                                    if (p0Var3.c(a0Var4)) {
                                        list2 = (List) nVar.c(a0Var4);
                                        if (list2.size() < a0Var.b) {
                                            defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                            return null;
                                        }
                                        a1Var3 = new androidx.collection.a1(0);
                                        h0VarA = androidx.collection.t0.a();
                                        a1Var4 = a1Var2;
                                        if (a1Var4.f2099a) {
                                            androidx.collection.b1.a(a1Var4);
                                        }
                                        if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                            z5 = z4;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                            a0Var5 = new androidx.collection.a0();
                                            iArr = a0Var.f2098a;
                                            i12 = a0Var.b;
                                            for (i10 = 0; i10 < i12; i10++) {
                                                a0Var5.a(iArr[i10]);
                                            }
                                            arrayList2 = new ArrayList();
                                            size6 = list2.size();
                                            i13 = 0;
                                            while (i13 < size6) {
                                                fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                                h0Var.getClass();
                                                int i31113 = size6;
                                                str4 = fVar.f8220a;
                                                if (h0Var.d(str4) >= 0) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                if (z6) {
                                                    int iE7 = h0Var.e(str4);
                                                    a1Var3.d(iE7, str4);
                                                    h0VarA.h(iE7, str4);
                                                    a0Var5.e(iE7);
                                                    eVar.b(new androidx.core.view.accessibility.b(iE7, str4));
                                                } else {
                                                    arrayList2.add(fVar);
                                                }
                                                i13++;
                                                size6 = i31113;
                                                h0Var = h0Var;
                                            }
                                            size7 = arrayList2.size();
                                            for (i14 = 0; i14 < size7; i14++) {
                                                androidx.compose.ui.semantics.f fVar1111 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                                int iC13 = a0Var5.c(i14);
                                                String str118 = fVar1111.f8220a;
                                                a1Var3.d(iC13, str118);
                                                h0VarA.h(iC13, str118);
                                                eVar.b(new androidx.core.view.accessibility.b(iC13, str118));
                                            }
                                        } else {
                                            size5 = list2.size();
                                            for (i11 = 0; i11 < size5; i11++) {
                                                androidx.compose.ui.semantics.f fVar1112 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                                int iC14 = a0Var.c(i11);
                                                String str119 = fVar1112.f8220a;
                                                String str1110 = fVar1112.f8220a;
                                                a1Var3.d(iC14, str119);
                                                h0VarA.h(iC14, str1110);
                                                eVar.b(new androidx.core.view.accessibility.b(iC14, str1110));
                                            }
                                        }
                                        yVar.o.d(i7, a1Var3);
                                        a1Var4.d(i7, h0VarA);
                                    }
                                }
                                eVar.x(m1.b(tVar2, resources10));
                                iD = yVar.y.d(i7);
                                if (iD != -1) {
                                    cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                                    if (cVarV2 != null) {
                                        accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                                        uVar = uVar3;
                                    } else {
                                        uVar = uVar3;
                                        accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                                    }
                                    bundle = null;
                                    yVar.a(i7, eVar, yVar.A, null);
                                } else {
                                    bundle = null;
                                    uVar = uVar3;
                                }
                                iD2 = yVar.z.d(i7);
                                if (iD2 != -1) {
                                    eVar.E(cVarV);
                                    yVar.a(i7, eVar, yVar.B, bundle);
                                }
                                str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                                if (str3 != null) {
                                    eVar.n(str3);
                                }
                                eVar2 = eVar;
                            } else {
                                yVar = yVar2;
                                i8 = 2;
                            }
                            z2 = true;
                            accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                            if (tVar2.o()) {
                                tVarL2 = tVar2.l();
                                tVarL2.getClass();
                            } else {
                                tVarL2 = tVar2;
                            }
                            if (tVarL2.n().f()) {
                                accessibilityNodeInfo4.setVisibleToUser(false);
                            }
                            hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                            if (hVar != null) {
                                i15 = hVar.f8221a;
                                if (i15 == 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    if (i15 == 1) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (!z18) {
                                        i8 = 1;
                                    }
                                } else {
                                    i8 = 1;
                                }
                                accessibilityNodeInfo5.setLiveRegion(i8);
                            }
                            eVar.o(false);
                            aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                            if (aVar != null) {
                                boolean zE11 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                                if (kVar3 == null) {
                                    z13 = false;
                                } else {
                                    z13 = true;
                                }
                                if (z13) {
                                    z14 = true;
                                } else {
                                    if (kVar3 == null) {
                                        z16 = false;
                                    } else {
                                        z16 = true;
                                    }
                                    if (z16) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                }
                                if (z14) {
                                    z15 = true;
                                } else {
                                    z15 = true;
                                }
                                eVar.o(z15);
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                                }
                            }
                            accessibilityNodeInfo4.setLongClickable(false);
                            aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                            if (aVar2 != null) {
                                accessibilityNodeInfo4.setLongClickable(true);
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                                }
                            }
                            aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                            if (aVar3 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                            }
                            if (m1.a(tVar2)) {
                                aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                                if (aVar13 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                                }
                                aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                                if (aVar14 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                                }
                                aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                                if (aVar15 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                                }
                                aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                                if (aVar16 != null) {
                                    primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                                    }
                                }
                            }
                            strK = y.k(tVar2);
                            if (strK != null) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (!z3) {
                                accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                                aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                                if (aVar12 != null) {
                                    str5 = aVar12.f8214a;
                                } else {
                                    str5 = null;
                                }
                                eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                                eVar.a(256);
                                eVar.a(512);
                                accessibilityNodeInfo4.setMovementGranularities(11);
                                list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list3 != null) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                        f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                        if (f0VarD != null) {
                                            nVarX = f0VarD.x();
                                            if (nVarX != null) {
                                                zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                            } else {
                                                zE = false;
                                            }
                                            if (zE) {
                                            }
                                        }
                                    } else {
                                        f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                        if (f0VarD != null) {
                                            nVarX = f0VarD.x();
                                            if (nVarX != null) {
                                                zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                            } else {
                                                zE = false;
                                            }
                                            if (zE) {
                                            }
                                        }
                                    }
                                    if (!z12) {
                                        accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                    }
                                }
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                arrayList3 = new ArrayList();
                                arrayList3.add("androidx.compose.ui.semantics.id");
                                charSequenceH = eVar.h();
                                if (charSequenceH != null) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (!z10) {
                                    arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                }
                                if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                                    arrayList3.add("androidx.compose.ui.semantics.testTag");
                                }
                                if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                                    arrayList3.add("androidx.compose.ui.semantics.shapeType");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                                }
                                eVar.k(arrayList3);
                            }
                            jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                            if (jVar != null) {
                                f2 = jVar.f8226a;
                                fVar2 = jVar.b;
                                a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                                if (p0Var3.c(a0Var6)) {
                                    eVar.n("android.widget.SeekBar");
                                } else {
                                    eVar.n("android.widget.ProgressBar");
                                }
                                if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                                    accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                                }
                                if (p0Var3.c(a0Var6)) {
                                    fFloatValue = ((Number) fVar2.a()).floatValue();
                                    fFloatValue2 = ((Number) fVar2.b()).floatValue();
                                    if (fFloatValue < fFloatValue2) {
                                        fFloatValue = fFloatValue2;
                                    }
                                    if (f2 < fFloatValue) {
                                        eVar.b(androidx.core.view.accessibility.b.f9873i);
                                    }
                                    fFloatValue3 = ((Number) fVar2.b()).floatValue();
                                    fFloatValue4 = ((Number) fVar2.a()).floatValue();
                                    if (fFloatValue3 > fFloatValue4) {
                                        fFloatValue3 = fFloatValue4;
                                    }
                                    if (f2 > fFloatValue3) {
                                        eVar.b(androidx.core.view.accessibility.b.f9874j);
                                    }
                                }
                            }
                            if (m1.a(tVar2)) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                            }
                            dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                            if (dVar != null) {
                                eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                            } else {
                                arrayList = new ArrayList();
                                if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                    listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                                    size4 = listJ2.size();
                                    while (i9 < size4) {
                                        tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                        if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                            arrayList.add(tVar3);
                                        }
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                                    if (zH) {
                                        size2 = 1;
                                    } else {
                                        size2 = arrayList.size();
                                    }
                                    if (zH) {
                                        size3 = arrayList.size();
                                    } else {
                                        size3 = 1;
                                    }
                                    eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                                }
                            }
                            com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                            lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                            androidx.compose.ui.semantics.a aVar114 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                            if (lVar != null) {
                                if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                                    z7 = true;
                                } else {
                                    z7 = true;
                                }
                                if (!z7) {
                                    eVar.n("android.widget.HorizontalScrollView");
                                }
                                if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    eVar.y(true);
                                }
                                if (m1.a(tVar2)) {
                                    if (y.q(lVar)) {
                                        eVar.b(androidx.core.view.accessibility.b.f9873i);
                                        if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (z9) {
                                            bVar2 = androidx.core.view.accessibility.b.q;
                                        } else {
                                            bVar2 = androidx.core.view.accessibility.b.o;
                                        }
                                        eVar.b(bVar2);
                                    }
                                    if (y.p(lVar)) {
                                        eVar.b(androidx.core.view.accessibility.b.f9874j);
                                        if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            bVar = androidx.core.view.accessibility.b.o;
                                        } else {
                                            bVar = androidx.core.view.accessibility.b.q;
                                        }
                                        eVar.b(bVar);
                                    }
                                }
                            }
                            lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                            if (lVar2 != null) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            if (Build.VERSION.SDK_INT >= 29) {
                                nVar2 = tVar2.f8248d;
                                androidx.compose.ui.semantics.k kVar16 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                                if (m1.a(tVar2)) {
                                    aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                                    if (aVar7 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                                    }
                                    aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                                    if (aVar8 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                                    }
                                    aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                                    if (aVar9 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                                    }
                                    aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                                    if (aVar10 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                                    }
                                }
                            }
                            eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                            if (m1.a(tVar2)) {
                                aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                                if (aVar4 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                                }
                                aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                                if (aVar5 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                                }
                                aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                                if (aVar6 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                                }
                                a0Var4 = androidx.compose.ui.semantics.m.x;
                                if (p0Var3.c(a0Var4)) {
                                    list2 = (List) nVar.c(a0Var4);
                                    if (list2.size() < a0Var.b) {
                                        defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                        return null;
                                    }
                                    a1Var3 = new androidx.collection.a1(0);
                                    h0VarA = androidx.collection.t0.a();
                                    a1Var4 = a1Var2;
                                    if (a1Var4.f2099a) {
                                        androidx.collection.b1.a(a1Var4);
                                    }
                                    if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                        z5 = z4;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                        a0Var5 = new androidx.collection.a0();
                                        iArr = a0Var.f2098a;
                                        i12 = a0Var.b;
                                        while (i10 < i12) {
                                            a0Var5.a(iArr[i10]);
                                        }
                                        arrayList2 = new ArrayList();
                                        size6 = list2.size();
                                        i13 = 0;
                                        while (i13 < size6) {
                                            fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                            h0Var.getClass();
                                            int i31114 = size6;
                                            str4 = fVar.f8220a;
                                            if (h0Var.d(str4) >= 0) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                int iE8 = h0Var.e(str4);
                                                a1Var3.d(iE8, str4);
                                                h0VarA.h(iE8, str4);
                                                a0Var5.e(iE8);
                                                eVar.b(new androidx.core.view.accessibility.b(iE8, str4));
                                            } else {
                                                arrayList2.add(fVar);
                                            }
                                            i13++;
                                            size6 = i31114;
                                            h0Var = h0Var;
                                        }
                                        size7 = arrayList2.size();
                                        while (i14 < size7) {
                                            androidx.compose.ui.semantics.f fVar1113 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                            int iC15 = a0Var5.c(i14);
                                            String str1111 = fVar1113.f8220a;
                                            a1Var3.d(iC15, str1111);
                                            h0VarA.h(iC15, str1111);
                                            eVar.b(new androidx.core.view.accessibility.b(iC15, str1111));
                                        }
                                    } else {
                                        size5 = list2.size();
                                        while (i11 < size5) {
                                            androidx.compose.ui.semantics.f fVar1114 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                            int iC16 = a0Var.c(i11);
                                            String str1112 = fVar1114.f8220a;
                                            String str1113 = fVar1114.f8220a;
                                            a1Var3.d(iC16, str1112);
                                            h0VarA.h(iC16, str1113);
                                            eVar.b(new androidx.core.view.accessibility.b(iC16, str1113));
                                        }
                                    }
                                    yVar.o.d(i7, a1Var3);
                                    a1Var4.d(i7, h0VarA);
                                }
                            }
                            eVar.x(m1.b(tVar2, resources10));
                            iD = yVar.y.d(i7);
                            if (iD != -1) {
                                cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                                if (cVarV2 != null) {
                                    accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                                    uVar = uVar3;
                                } else {
                                    uVar = uVar3;
                                    accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                                }
                                bundle = null;
                                yVar.a(i7, eVar, yVar.A, null);
                            } else {
                                bundle = null;
                                uVar = uVar3;
                            }
                            iD2 = yVar.z.d(i7);
                            if (iD2 != -1) {
                                eVar.E(cVarV);
                                yVar.a(i7, eVar, yVar.B, bundle);
                            }
                            str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                            if (str3 != null) {
                                eVar.n(str3);
                            }
                            eVar2 = eVar;
                        }
                        if (i31 == i32) {
                            eVar.w(resources.getString(androidx.compose.ui.t.tab));
                        } else {
                            if (i31 == 2) {
                                eVar.w(resources.getString(androidx.compose.ui.t.switch_role));
                            } else {
                                strH0 = com.facebook.appevents.c.H0(i31);
                                a1Var2 = a1Var;
                                if (i31 == 5) {
                                    eVar.n(strH0);
                                } else {
                                    eVar.n(strH0);
                                }
                            }
                            accessibilityNodeInfoObtain.setPackageName(uVar3.getContext().getPackageName());
                            accessibilityNodeInfoObtain.setImportantForAccessibility(androidx.compose.ui.semantics.o.g(tVar7));
                            if (i3 >= 34) {
                                zA = androidx.compose.foundation.text.input.internal.k.a(accessibilityManager);
                            } else {
                                zA = true;
                            }
                            listJ = androidx.compose.ui.semantics.t.j(4, tVar7);
                            size = listJ.size();
                            z = zA;
                            i4 = 0;
                            i5 = 0;
                            while (true) {
                                accessibilityNodeInfo = eVar.f9883a;
                                if (i5 < size) {
                                    break;
                                    break;
                                }
                                int i31115 = size;
                                tVar5 = (androidx.compose.ui.semantics.t) listJ.get(i5);
                                List list9 = listJ;
                                pVarJ = yVar2.j();
                                int i31116 = i5;
                                i30 = tVar5.f8250f;
                                if (pVarJ.a(i30)) {
                                    cVar2 = uVar3.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(tVar5.f8247c);
                                    if (i30 != -1) {
                                        if (cVar2 != null) {
                                            accessibilityNodeInfoObtain.addChild(cVar2);
                                        } else {
                                            uVar2 = (androidx.compose.ui.semantics.u) yVar2.j().b(i30);
                                            if (uVar2 != null) {
                                                zE2 = false;
                                            } else {
                                                zE2 = false;
                                            }
                                            if (z) {
                                                accessibilityNodeInfo.addChild(uVar3, i30);
                                            } else {
                                                accessibilityNodeInfo.addChild(uVar3, i30);
                                            }
                                        }
                                        zVar.f(i30, i4);
                                        i4++;
                                    }
                                }
                                i5 = i31116 + 1;
                                listJ = list9;
                                size = i31115;
                            }
                            if (i2 == yVar2.f8167h) {
                                accessibilityNodeInfo.setAccessibilityFocused(true);
                                eVar.b(androidx.core.view.accessibility.b.f9872h);
                            } else {
                                accessibilityNodeInfo.setAccessibilityFocused(false);
                                eVar.b(androidx.core.view.accessibility.b.f9871g);
                            }
                            hVarG = m1.g(tVar7);
                            if (hVarG != null) {
                                fontFamilyResolver = uVar3.getFontFamilyResolver();
                                density = uVar3.getDensity();
                                cVar = yVar2.C;
                                String str1114 = hVarG.b;
                                list4 = hVarG.f8469a;
                                spannableString2 = new SpannableString(str1114);
                                arrayList4 = hVarG.f8470c;
                                if (arrayList4 != null) {
                                    size13 = arrayList4.size();
                                    i23 = 0;
                                    while (i23 < size13) {
                                        int i31117 = size13;
                                        androidx.compose.ui.text.f fVar1115 = (androidx.compose.ui.text.f) arrayList4.get(i23);
                                        ArrayList arrayList11 = arrayList4;
                                        androidx.compose.ui.text.s0 s0Var5 = (androidx.compose.ui.text.s0) fVar1115.f8400a;
                                        i24 = fVar1115.b;
                                        i25 = fVar1115.f8401c;
                                        int i31118 = i23;
                                        s0VarA = androidx.compose.ui.text.s0.a(s0Var5, 0L, 0L, null, null, 0L, null, 65503);
                                        androidx.compose.ui.text.style.n nVar8 = s0VarA.f8633a;
                                        oVar = s0VarA.f8641j;
                                        androidx.compose.ui.semantics.k kVar17 = kVar;
                                        kVar4 = s0VarA.f8644m;
                                        androidx.compose.ui.semantics.t tVar12 = tVar7;
                                        iVar = s0VarA.f8637f;
                                        Resources resources11 = resources;
                                        pVar = s0VarA.f8635d;
                                        androidx.collection.p0 p0Var8 = p0Var;
                                        AccessibilityNodeInfo accessibilityNodeInfo10 = accessibilityNodeInfoObtain;
                                        kotlin.jvm.internal.u.b0(spannableString2, nVar8.b(), i24, i25);
                                        spannableString4 = spannableString2;
                                        kotlin.jvm.internal.u.c0(spannableString4, s0VarA.b, density, i24, i25);
                                        tVar4 = s0VarA.f8634c;
                                        if (tVar4 == null) {
                                            if (tVar4 == null) {
                                                tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                            }
                                            if (pVar != null) {
                                                i26 = pVar.f8446a;
                                            } else {
                                                i26 = 0;
                                            }
                                            StyleSpan styleSpan8 = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                            i27 = 33;
                                            spannableString4.setSpan(styleSpan8, i24, i25, 33);
                                        } else {
                                            if (tVar4 == null) {
                                                tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                            }
                                            if (pVar != null) {
                                                i26 = pVar.f8446a;
                                            } else {
                                                i26 = 0;
                                            }
                                            StyleSpan styleSpan9 = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                            i27 = 33;
                                            spannableString4.setSpan(styleSpan9, i24, i25, 33);
                                        }
                                        if (iVar == null) {
                                            if (iVar instanceof androidx.compose.ui.text.font.v) {
                                                spannableString4.setSpan(new TypefaceSpan(((androidx.compose.ui.text.font.v) iVar).f8462f), i24, i25, i27);
                                            } else if (Build.VERSION.SDK_INT >= 28) {
                                                qVar = s0VarA.f8636e;
                                                if (qVar != null) {
                                                    i29 = qVar.f8447a;
                                                } else {
                                                    i29 = Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
                                                }
                                                Object value5 = ((androidx.compose.ui.text.font.k) fontFamilyResolver).b(iVar, androidx.compose.ui.text.font.t.f8453g, 0, i29).getValue();
                                                value5.getClass();
                                                i27 = 33;
                                                spannableString4.setSpan(androidx.compose.foundation.text.contextmenu.internal.z.r((Typeface) value5), i24, i25, 33);
                                            } else {
                                                i27 = 33;
                                            }
                                        }
                                        if (kVar4 != null) {
                                            i28 = kVar4.f8662a;
                                            if ((i28 | 1) == i28) {
                                                spannableString4.setSpan(new UnderlineSpan(), i24, i25, i27);
                                            }
                                            if ((i28 | 2) == i28) {
                                                spannableString4.setSpan(new StrikethroughSpan(), i24, i25, i27);
                                            }
                                        }
                                        if (oVar != null) {
                                            spannableString4.setSpan(new ScaleXSpan(oVar.f8666a), i24, i25, i27);
                                        }
                                        bVar3 = s0VarA.f8642k;
                                        if (bVar3 != null) {
                                            spannableString4.setSpan(coil3.network.g.H(bVar3), i24, i25, i27);
                                        }
                                        j2 = s0VarA.f8643l;
                                        if (j2 != 16) {
                                            spannableString4.setSpan(new BackgroundColorSpan(androidx.compose.ui.graphics.i0.o(j2)), i24, i25, i27);
                                        }
                                        i23 = i31118 + 1;
                                        spannableString2 = spannableString4;
                                        accessibilityNodeInfo = accessibilityNodeInfo;
                                        size13 = i31117;
                                        arrayList4 = arrayList11;
                                        kVar = kVar17;
                                        tVar7 = tVar12;
                                        resources = resources11;
                                        accessibilityNodeInfoObtain = accessibilityNodeInfo10;
                                        p0Var = p0Var8;
                                    }
                                }
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                tVar = tVar7;
                                kVar2 = kVar;
                                p0Var2 = p0Var;
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                                spannableString3 = spannableString2;
                                resources2 = resources;
                                int length9 = str1114.length();
                                if (list4 != null) {
                                    arrayList5 = new ArrayList(list4.size());
                                    size12 = list4.size();
                                    while (i22 < size12) {
                                        Object obj10 = list4.get(i22);
                                        fVar5 = (androidx.compose.ui.text.f) obj10;
                                        if (!(fVar5.f8400a instanceof androidx.compose.ui.text.e1)) {
                                        }
                                    }
                                } else {
                                    arrayList5 = EmptyList.f87280a;
                                }
                                arrayList5.getClass();
                                size8 = ((Collection) arrayList5).size();
                                while (i16 < size8) {
                                    androidx.compose.ui.text.f fVar1116 = (androidx.compose.ui.text.f) arrayList5.get(i16);
                                    spannableString3.setSpan(coil3.svg.internal.a.V((androidx.compose.ui.text.e1) fVar1116.f8400a), fVar1116.b, fVar1116.f8401c, 33);
                                }
                                int length10 = str1114.length();
                                if (list4 != null) {
                                    arrayList6 = new ArrayList(list4.size());
                                    size11 = list4.size();
                                    while (i21 < size11) {
                                        Object obj11 = list4.get(i21);
                                        fVar4 = (androidx.compose.ui.text.f) obj11;
                                        if (!(fVar4.f8400a instanceof androidx.compose.ui.text.d1)) {
                                        }
                                    }
                                } else {
                                    arrayList6 = EmptyList.f87280a;
                                }
                                arrayList6.getClass();
                                size9 = ((Collection) arrayList6).size();
                                while (i17 < size9) {
                                    androidx.compose.ui.text.f fVar1117 = (androidx.compose.ui.text.f) arrayList6.get(i17);
                                    d1Var = (androidx.compose.ui.text.d1) fVar1117.f8400a;
                                    int i31119 = fVar1117.b;
                                    int i311110 = fVar1117.f8401c;
                                    weakHashMap2 = (WeakHashMap) cVar.b;
                                    uRLSpan = weakHashMap2.get(d1Var);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(d1Var.a());
                                        weakHashMap2.put(d1Var, uRLSpan);
                                    }
                                    spannableString3.setSpan((URLSpan) uRLSpan, i31119, i311110, 33);
                                }
                                listA = hVarG.a(str1114.length());
                                size10 = listA.size();
                                while (i18 < size10) {
                                    fVar3 = (androidx.compose.ui.text.f) listA.get(i18);
                                    i19 = fVar3.b;
                                    obj = fVar3.f8400a;
                                    i20 = fVar3.f8401c;
                                    if (i19 != i20) {
                                        vVar = (androidx.compose.ui.text.v) obj;
                                        if (vVar instanceof androidx.compose.ui.text.u) {
                                            weakHashMap = (WeakHashMap) cVar.f16242d;
                                            gVar = weakHashMap.get(fVar3);
                                            if (gVar == null) {
                                                gVar = new androidx.compose.ui.text.platform.g(vVar);
                                                weakHashMap.put(fVar3, gVar);
                                            }
                                            spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                        } else {
                                            weakHashMap = (WeakHashMap) cVar.f16242d;
                                            gVar = weakHashMap.get(fVar3);
                                            if (gVar == null) {
                                                gVar = new androidx.compose.ui.text.platform.g(vVar);
                                                weakHashMap.put(fVar3, gVar);
                                            }
                                            spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                        }
                                    }
                                }
                                spannableString = (SpannableString) y.G(spannableString3);
                            } else {
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                tVar = tVar7;
                                kVar2 = kVar;
                                p0Var2 = p0Var;
                                accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                                zVar = zVar;
                                resources2 = resources;
                                spannableString = null;
                            }
                            eVar.B(spannableString);
                            a0Var2 = androidx.compose.ui.semantics.w.M;
                            p0Var3 = p0Var2;
                            if (p0Var3.c(a0Var2)) {
                                accessibilityNodeInfo5 = accessibilityNodeInfo3;
                                accessibilityNodeInfo5.setContentInvalid(true);
                                accessibilityNodeInfo4 = accessibilityNodeInfo2;
                                accessibilityNodeInfo4.setError((CharSequence) androidx.compose.ui.semantics.o.e(nVar, a0Var2));
                            } else {
                                accessibilityNodeInfo4 = accessibilityNodeInfo2;
                                accessibilityNodeInfo5 = accessibilityNodeInfo3;
                            }
                            tVar2 = tVar;
                            Resources resources12 = resources2;
                            strF = m1.f(tVar2, resources12);
                            if (Build.VERSION.SDK_INT >= 30) {
                                androidx.core.view.i.c(accessibilityNodeInfo4, strF);
                            } else {
                                accessibilityNodeInfo4.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strF);
                            }
                            eVar.m(m1.e(tVar2));
                            toggleableState = (ToggleableState) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.K);
                            if (toggleableState != null) {
                                if (toggleableState == ToggleableState.On) {
                                    accessibilityNodeInfo4.setChecked(true);
                                } else if (toggleableState == ToggleableState.Off) {
                                    accessibilityNodeInfo4.setChecked(false);
                                }
                            }
                            bool = (Boolean) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J);
                            if (bool != null) {
                                zBooleanValue2 = bool.booleanValue();
                                if (kVar2 == null) {
                                    kVar3 = kVar2;
                                    i6 = 4;
                                } else {
                                    kVar3 = kVar2;
                                    i6 = 4;
                                    if (kVar3.f8227a == 4) {
                                        eVar.z(zBooleanValue2);
                                    }
                                }
                                accessibilityNodeInfo4.setChecked(zBooleanValue2);
                            } else {
                                kVar3 = kVar2;
                                i6 = 4;
                            }
                            if (nVar.f8242c) {
                                list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list != null) {
                                    str = (String) CollectionsKt.firstOrNull(list);
                                } else {
                                    str = null;
                                }
                                eVar.r(str);
                            } else {
                                list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list != null) {
                                    str = (String) CollectionsKt.firstOrNull(list);
                                } else {
                                    str = null;
                                }
                                eVar.r(str);
                            }
                            str2 = (String) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.A);
                            if (str2 != null) {
                                tVarL3 = tVar2;
                                while (true) {
                                    if (tVarL3 != null) {
                                        zBooleanValue = false;
                                        break;
                                    }
                                    nVar3 = tVarL3.f8248d;
                                    a0Var7 = androidx.compose.ui.semantics.x.f8267a;
                                    if (nVar3.f8241a.c(a0Var7)) {
                                        zBooleanValue = ((Boolean) nVar3.c(a0Var7)).booleanValue();
                                        break;
                                    }
                                    tVarL3 = tVarL3.l();
                                }
                                if (zBooleanValue) {
                                    accessibilityNodeInfo5.setViewIdResourceName(str2);
                                }
                            }
                            if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8261h)) != null) {
                                eVar.t(true);
                            }
                            if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8262i)) != null) {
                                eVar.C();
                            }
                            i7 = i2;
                            if (i7 != -1) {
                                iD3 = zVar.d(tVar2.f8250f);
                                if (iD3 != -1) {
                                    accessibilityNodeInfo5.setDrawingOrder(iD3);
                                } else {
                                    Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                                }
                            }
                            accessibilityNodeInfo5.setPassword(p0Var3.c(androidx.compose.ui.semantics.w.L));
                            Object objE5 = androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.O);
                            bool2 = Boolean.TRUE;
                            accessibilityNodeInfo5.setEditable(Intrinsics.e(objE5, bool2));
                            num = (Integer) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.P);
                            if (num != null) {
                                iIntValue2 = num.intValue();
                            } else {
                                iIntValue2 = -1;
                            }
                            accessibilityNodeInfo4.setMaxTextLength(iIntValue2);
                            eVar.s(m1.a(tVar2));
                            a0Var3 = androidx.compose.ui.semantics.w.f8265l;
                            accessibilityNodeInfo4.setFocusable(p0Var3.c(a0Var3));
                            if (accessibilityNodeInfo5.isFocusable()) {
                                accessibilityNodeInfo4.setFocused(((Boolean) nVar.c(a0Var3)).booleanValue());
                                if (accessibilityNodeInfo5.isFocused()) {
                                    i8 = 2;
                                    eVar.a(2);
                                    yVar = yVar2;
                                    yVar.f8168i = i7;
                                } else {
                                    yVar = yVar2;
                                    i8 = 2;
                                    z2 = true;
                                    eVar.a(1);
                                }
                                accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                                if (tVar2.o()) {
                                    tVarL2 = tVar2.l();
                                    tVarL2.getClass();
                                } else {
                                    tVarL2 = tVar2;
                                }
                                if (tVarL2.n().f()) {
                                    accessibilityNodeInfo4.setVisibleToUser(false);
                                }
                                hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                                if (hVar != null) {
                                    i15 = hVar.f8221a;
                                    if (i15 == 0) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    if (z17) {
                                        if (i15 == 1) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        if (!z18) {
                                            i8 = 1;
                                        }
                                    } else {
                                        i8 = 1;
                                    }
                                    accessibilityNodeInfo5.setLiveRegion(i8);
                                }
                                eVar.o(false);
                                aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                                if (aVar != null) {
                                    boolean zE12 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                                    if (kVar3 == null) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    if (z13) {
                                        z14 = true;
                                    } else {
                                        if (kVar3 == null) {
                                            z16 = false;
                                        } else {
                                            z16 = true;
                                        }
                                        if (z16) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                    }
                                    if (z14) {
                                        z15 = true;
                                    } else {
                                        z15 = true;
                                    }
                                    eVar.o(z15);
                                    if (m1.a(tVar2)) {
                                        eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                                    }
                                }
                                accessibilityNodeInfo4.setLongClickable(false);
                                aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                                if (aVar2 != null) {
                                    accessibilityNodeInfo4.setLongClickable(true);
                                    if (m1.a(tVar2)) {
                                        eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                                    }
                                }
                                aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                                if (aVar3 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                                }
                                if (m1.a(tVar2)) {
                                    aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                                    if (aVar13 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                                    }
                                    aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                                    if (aVar14 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                                    }
                                    aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                                    if (aVar15 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                                    }
                                    aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                                    if (aVar16 != null) {
                                        primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                                        if (primaryClipDescription != null) {
                                            zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                        } else {
                                            zHasMimeType = false;
                                        }
                                        if (zHasMimeType) {
                                            eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                                        }
                                    }
                                }
                                strK = y.k(tVar2);
                                if (strK != null) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                                    aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                                    if (aVar12 != null) {
                                        str5 = aVar12.f8214a;
                                    } else {
                                        str5 = null;
                                    }
                                    eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                                    eVar.a(256);
                                    eVar.a(512);
                                    accessibilityNodeInfo4.setMovementGranularities(11);
                                    list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                    if (list3 != null) {
                                        z11 = true;
                                    } else {
                                        z11 = true;
                                    }
                                    if (z11) {
                                        if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                            f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                            if (f0VarD != null) {
                                                nVarX = f0VarD.x();
                                                if (nVarX != null) {
                                                    zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                                } else {
                                                    zE = false;
                                                }
                                                if (zE) {
                                                }
                                            }
                                        } else {
                                            f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                            if (f0VarD != null) {
                                                nVarX = f0VarD.x();
                                                if (nVarX != null) {
                                                    zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                                } else {
                                                    zE = false;
                                                }
                                                if (zE) {
                                                }
                                            }
                                        }
                                        if (!z12) {
                                            accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                        }
                                    }
                                }
                                if (Build.VERSION.SDK_INT >= 26) {
                                    arrayList3 = new ArrayList();
                                    arrayList3.add("androidx.compose.ui.semantics.id");
                                    charSequenceH = eVar.h();
                                    if (charSequenceH != null) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                    }
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                                        arrayList3.add("androidx.compose.ui.semantics.testTag");
                                    }
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                                        arrayList3.add("androidx.compose.ui.semantics.shapeType");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                                        arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                                    }
                                    eVar.k(arrayList3);
                                }
                                jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                                if (jVar != null) {
                                    f2 = jVar.f8226a;
                                    fVar2 = jVar.b;
                                    a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                                    if (p0Var3.c(a0Var6)) {
                                        eVar.n("android.widget.SeekBar");
                                    } else {
                                        eVar.n("android.widget.ProgressBar");
                                    }
                                    if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                                        accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                                    }
                                    if (p0Var3.c(a0Var6)) {
                                        fFloatValue = ((Number) fVar2.a()).floatValue();
                                        fFloatValue2 = ((Number) fVar2.b()).floatValue();
                                        if (fFloatValue < fFloatValue2) {
                                            fFloatValue = fFloatValue2;
                                        }
                                        if (f2 < fFloatValue) {
                                            eVar.b(androidx.core.view.accessibility.b.f9873i);
                                        }
                                        fFloatValue3 = ((Number) fVar2.b()).floatValue();
                                        fFloatValue4 = ((Number) fVar2.a()).floatValue();
                                        if (fFloatValue3 > fFloatValue4) {
                                            fFloatValue3 = fFloatValue4;
                                        }
                                        if (f2 > fFloatValue3) {
                                            eVar.b(androidx.core.view.accessibility.b.f9874j);
                                        }
                                    }
                                }
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                                }
                                dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                                if (dVar != null) {
                                    eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                                } else {
                                    arrayList = new ArrayList();
                                    if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                        listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                                        size4 = listJ2.size();
                                        while (i9 < size4) {
                                            tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                            if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                                arrayList.add(tVar3);
                                            }
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                                        if (zH) {
                                            size2 = 1;
                                        } else {
                                            size2 = arrayList.size();
                                        }
                                        if (zH) {
                                            size3 = arrayList.size();
                                        } else {
                                            size3 = 1;
                                        }
                                        eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                                    }
                                }
                                com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                                lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                                androidx.compose.ui.semantics.a aVar115 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                                if (lVar != null) {
                                    if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                                        z7 = true;
                                    } else {
                                        z7 = true;
                                    }
                                    if (!z7) {
                                        eVar.n("android.widget.HorizontalScrollView");
                                    }
                                    if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        eVar.y(true);
                                    }
                                    if (m1.a(tVar2)) {
                                        if (y.q(lVar)) {
                                            eVar.b(androidx.core.view.accessibility.b.f9873i);
                                            if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            if (z9) {
                                                bVar2 = androidx.core.view.accessibility.b.q;
                                            } else {
                                                bVar2 = androidx.core.view.accessibility.b.o;
                                            }
                                            eVar.b(bVar2);
                                        }
                                        if (y.p(lVar)) {
                                            eVar.b(androidx.core.view.accessibility.b.f9874j);
                                            if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            if (z8) {
                                                bVar = androidx.core.view.accessibility.b.o;
                                            } else {
                                                bVar = androidx.core.view.accessibility.b.q;
                                            }
                                            eVar.b(bVar);
                                        }
                                    }
                                }
                                lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                                if (lVar2 != null) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                if (Build.VERSION.SDK_INT >= 29) {
                                    nVar2 = tVar2.f8248d;
                                    androidx.compose.ui.semantics.k kVar18 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                                    if (m1.a(tVar2)) {
                                        aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                                        if (aVar7 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                                        }
                                        aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                                        if (aVar8 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                                        }
                                        aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                                        if (aVar9 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                                        }
                                        aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                                        if (aVar10 != null) {
                                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                                        }
                                    }
                                }
                                eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                                if (m1.a(tVar2)) {
                                    aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                                    if (aVar4 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                                    }
                                    aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                                    if (aVar5 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                                    }
                                    aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                                    if (aVar6 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                                    }
                                    a0Var4 = androidx.compose.ui.semantics.m.x;
                                    if (p0Var3.c(a0Var4)) {
                                        list2 = (List) nVar.c(a0Var4);
                                        if (list2.size() < a0Var.b) {
                                            defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                            return null;
                                        }
                                        a1Var3 = new androidx.collection.a1(0);
                                        h0VarA = androidx.collection.t0.a();
                                        a1Var4 = a1Var2;
                                        if (a1Var4.f2099a) {
                                            androidx.collection.b1.a(a1Var4);
                                        }
                                        if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                            z5 = z4;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                            a0Var5 = new androidx.collection.a0();
                                            iArr = a0Var.f2098a;
                                            i12 = a0Var.b;
                                            while (i10 < i12) {
                                                a0Var5.a(iArr[i10]);
                                            }
                                            arrayList2 = new ArrayList();
                                            size6 = list2.size();
                                            i13 = 0;
                                            while (i13 < size6) {
                                                fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                                h0Var.getClass();
                                                int i311111 = size6;
                                                str4 = fVar.f8220a;
                                                if (h0Var.d(str4) >= 0) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                if (z6) {
                                                    int iE9 = h0Var.e(str4);
                                                    a1Var3.d(iE9, str4);
                                                    h0VarA.h(iE9, str4);
                                                    a0Var5.e(iE9);
                                                    eVar.b(new androidx.core.view.accessibility.b(iE9, str4));
                                                } else {
                                                    arrayList2.add(fVar);
                                                }
                                                i13++;
                                                size6 = i311111;
                                                h0Var = h0Var;
                                            }
                                            size7 = arrayList2.size();
                                            while (i14 < size7) {
                                                androidx.compose.ui.semantics.f fVar1118 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                                int iC17 = a0Var5.c(i14);
                                                String str1115 = fVar1118.f8220a;
                                                a1Var3.d(iC17, str1115);
                                                h0VarA.h(iC17, str1115);
                                                eVar.b(new androidx.core.view.accessibility.b(iC17, str1115));
                                            }
                                        } else {
                                            size5 = list2.size();
                                            while (i11 < size5) {
                                                androidx.compose.ui.semantics.f fVar1119 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                                int iC18 = a0Var.c(i11);
                                                String str1116 = fVar1119.f8220a;
                                                String str1117 = fVar1119.f8220a;
                                                a1Var3.d(iC18, str1116);
                                                h0VarA.h(iC18, str1117);
                                                eVar.b(new androidx.core.view.accessibility.b(iC18, str1117));
                                            }
                                        }
                                        yVar.o.d(i7, a1Var3);
                                        a1Var4.d(i7, h0VarA);
                                    }
                                }
                                eVar.x(m1.b(tVar2, resources12));
                                iD = yVar.y.d(i7);
                                if (iD != -1) {
                                    cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                                    if (cVarV2 != null) {
                                        accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                                        uVar = uVar3;
                                    } else {
                                        uVar = uVar3;
                                        accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                                    }
                                    bundle = null;
                                    yVar.a(i7, eVar, yVar.A, null);
                                } else {
                                    bundle = null;
                                    uVar = uVar3;
                                }
                                iD2 = yVar.z.d(i7);
                                if (iD2 != -1) {
                                    eVar.E(cVarV);
                                    yVar.a(i7, eVar, yVar.B, bundle);
                                }
                                str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                                if (str3 != null) {
                                    eVar.n(str3);
                                }
                                eVar2 = eVar;
                            } else {
                                yVar = yVar2;
                                i8 = 2;
                            }
                            z2 = true;
                            accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                            if (tVar2.o()) {
                                tVarL2 = tVar2.l();
                                tVarL2.getClass();
                            } else {
                                tVarL2 = tVar2;
                            }
                            if (tVarL2.n().f()) {
                                accessibilityNodeInfo4.setVisibleToUser(false);
                            }
                            hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                            if (hVar != null) {
                                i15 = hVar.f8221a;
                                if (i15 == 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    if (i15 == 1) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (!z18) {
                                        i8 = 1;
                                    }
                                } else {
                                    i8 = 1;
                                }
                                accessibilityNodeInfo5.setLiveRegion(i8);
                            }
                            eVar.o(false);
                            aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                            if (aVar != null) {
                                boolean zE13 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                                if (kVar3 == null) {
                                    z13 = false;
                                } else {
                                    z13 = true;
                                }
                                if (z13) {
                                    z14 = true;
                                } else {
                                    if (kVar3 == null) {
                                        z16 = false;
                                    } else {
                                        z16 = true;
                                    }
                                    if (z16) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                }
                                if (z14) {
                                    z15 = true;
                                } else {
                                    z15 = true;
                                }
                                eVar.o(z15);
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                                }
                            }
                            accessibilityNodeInfo4.setLongClickable(false);
                            aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                            if (aVar2 != null) {
                                accessibilityNodeInfo4.setLongClickable(true);
                                if (m1.a(tVar2)) {
                                    eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                                }
                            }
                            aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                            if (aVar3 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                            }
                            if (m1.a(tVar2)) {
                                aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                                if (aVar13 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                                }
                                aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                                if (aVar14 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                                }
                                aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                                if (aVar15 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                                }
                                aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                                if (aVar16 != null) {
                                    primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                                    }
                                }
                            }
                            strK = y.k(tVar2);
                            if (strK != null) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (!z3) {
                                accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                                aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                                if (aVar12 != null) {
                                    str5 = aVar12.f8214a;
                                } else {
                                    str5 = null;
                                }
                                eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                                eVar.a(256);
                                eVar.a(512);
                                accessibilityNodeInfo4.setMovementGranularities(11);
                                list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                                if (list3 != null) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                        f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                        if (f0VarD != null) {
                                            nVarX = f0VarD.x();
                                            if (nVarX != null) {
                                                zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                            } else {
                                                zE = false;
                                            }
                                            if (zE) {
                                            }
                                        }
                                    } else {
                                        f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                        if (f0VarD != null) {
                                            nVarX = f0VarD.x();
                                            if (nVarX != null) {
                                                zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                            } else {
                                                zE = false;
                                            }
                                            if (zE) {
                                            }
                                        }
                                    }
                                    if (!z12) {
                                        accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                    }
                                }
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                arrayList3 = new ArrayList();
                                arrayList3.add("androidx.compose.ui.semantics.id");
                                charSequenceH = eVar.h();
                                if (charSequenceH != null) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (!z10) {
                                    arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                }
                                if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                                    arrayList3.add("androidx.compose.ui.semantics.testTag");
                                }
                                if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                                    arrayList3.add("androidx.compose.ui.semantics.shapeType");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                                    arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                                }
                                eVar.k(arrayList3);
                            }
                            jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                            if (jVar != null) {
                                f2 = jVar.f8226a;
                                fVar2 = jVar.b;
                                a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                                if (p0Var3.c(a0Var6)) {
                                    eVar.n("android.widget.SeekBar");
                                } else {
                                    eVar.n("android.widget.ProgressBar");
                                }
                                if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                                    accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                                }
                                if (p0Var3.c(a0Var6)) {
                                    fFloatValue = ((Number) fVar2.a()).floatValue();
                                    fFloatValue2 = ((Number) fVar2.b()).floatValue();
                                    if (fFloatValue < fFloatValue2) {
                                        fFloatValue = fFloatValue2;
                                    }
                                    if (f2 < fFloatValue) {
                                        eVar.b(androidx.core.view.accessibility.b.f9873i);
                                    }
                                    fFloatValue3 = ((Number) fVar2.b()).floatValue();
                                    fFloatValue4 = ((Number) fVar2.a()).floatValue();
                                    if (fFloatValue3 > fFloatValue4) {
                                        fFloatValue3 = fFloatValue4;
                                    }
                                    if (f2 > fFloatValue3) {
                                        eVar.b(androidx.core.view.accessibility.b.f9874j);
                                    }
                                }
                            }
                            if (m1.a(tVar2)) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                            }
                            dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                            if (dVar != null) {
                                eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                            } else {
                                arrayList = new ArrayList();
                                if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                    listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                                    size4 = listJ2.size();
                                    while (i9 < size4) {
                                        tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                        if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                            arrayList.add(tVar3);
                                        }
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                                    if (zH) {
                                        size2 = 1;
                                    } else {
                                        size2 = arrayList.size();
                                    }
                                    if (zH) {
                                        size3 = arrayList.size();
                                    } else {
                                        size3 = 1;
                                    }
                                    eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                                }
                            }
                            com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                            lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                            androidx.compose.ui.semantics.a aVar116 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                            if (lVar != null) {
                                if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                                    z7 = true;
                                } else {
                                    z7 = true;
                                }
                                if (!z7) {
                                    eVar.n("android.widget.HorizontalScrollView");
                                }
                                if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    eVar.y(true);
                                }
                                if (m1.a(tVar2)) {
                                    if (y.q(lVar)) {
                                        eVar.b(androidx.core.view.accessibility.b.f9873i);
                                        if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (z9) {
                                            bVar2 = androidx.core.view.accessibility.b.q;
                                        } else {
                                            bVar2 = androidx.core.view.accessibility.b.o;
                                        }
                                        eVar.b(bVar2);
                                    }
                                    if (y.p(lVar)) {
                                        eVar.b(androidx.core.view.accessibility.b.f9874j);
                                        if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            bVar = androidx.core.view.accessibility.b.o;
                                        } else {
                                            bVar = androidx.core.view.accessibility.b.q;
                                        }
                                        eVar.b(bVar);
                                    }
                                }
                            }
                            lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                            if (lVar2 != null) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            if (Build.VERSION.SDK_INT >= 29) {
                                nVar2 = tVar2.f8248d;
                                androidx.compose.ui.semantics.k kVar19 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                                if (m1.a(tVar2)) {
                                    aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                                    if (aVar7 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                                    }
                                    aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                                    if (aVar8 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                                    }
                                    aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                                    if (aVar9 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                                    }
                                    aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                                    if (aVar10 != null) {
                                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                                    }
                                }
                            }
                            eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                            if (m1.a(tVar2)) {
                                aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                                if (aVar4 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                                }
                                aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                                if (aVar5 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                                }
                                aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                                if (aVar6 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                                }
                                a0Var4 = androidx.compose.ui.semantics.m.x;
                                if (p0Var3.c(a0Var4)) {
                                    list2 = (List) nVar.c(a0Var4);
                                    if (list2.size() < a0Var.b) {
                                        defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                        return null;
                                    }
                                    a1Var3 = new androidx.collection.a1(0);
                                    h0VarA = androidx.collection.t0.a();
                                    a1Var4 = a1Var2;
                                    if (a1Var4.f2099a) {
                                        androidx.collection.b1.a(a1Var4);
                                    }
                                    if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                        z5 = z4;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                        a0Var5 = new androidx.collection.a0();
                                        iArr = a0Var.f2098a;
                                        i12 = a0Var.b;
                                        while (i10 < i12) {
                                            a0Var5.a(iArr[i10]);
                                        }
                                        arrayList2 = new ArrayList();
                                        size6 = list2.size();
                                        i13 = 0;
                                        while (i13 < size6) {
                                            fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                            h0Var.getClass();
                                            int i311112 = size6;
                                            str4 = fVar.f8220a;
                                            if (h0Var.d(str4) >= 0) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            if (z6) {
                                                int iE10 = h0Var.e(str4);
                                                a1Var3.d(iE10, str4);
                                                h0VarA.h(iE10, str4);
                                                a0Var5.e(iE10);
                                                eVar.b(new androidx.core.view.accessibility.b(iE10, str4));
                                            } else {
                                                arrayList2.add(fVar);
                                            }
                                            i13++;
                                            size6 = i311112;
                                            h0Var = h0Var;
                                        }
                                        size7 = arrayList2.size();
                                        while (i14 < size7) {
                                            androidx.compose.ui.semantics.f fVar11110 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                            int iC19 = a0Var5.c(i14);
                                            String str1118 = fVar11110.f8220a;
                                            a1Var3.d(iC19, str1118);
                                            h0VarA.h(iC19, str1118);
                                            eVar.b(new androidx.core.view.accessibility.b(iC19, str1118));
                                        }
                                    } else {
                                        size5 = list2.size();
                                        while (i11 < size5) {
                                            androidx.compose.ui.semantics.f fVar11111 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                            int iC110 = a0Var.c(i11);
                                            String str1119 = fVar11111.f8220a;
                                            String str11110 = fVar11111.f8220a;
                                            a1Var3.d(iC110, str1119);
                                            h0VarA.h(iC110, str11110);
                                            eVar.b(new androidx.core.view.accessibility.b(iC110, str11110));
                                        }
                                    }
                                    yVar.o.d(i7, a1Var3);
                                    a1Var4.d(i7, h0VarA);
                                }
                            }
                            eVar.x(m1.b(tVar2, resources12));
                            iD = yVar.y.d(i7);
                            if (iD != -1) {
                                cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                                if (cVarV2 != null) {
                                    accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                                    uVar = uVar3;
                                } else {
                                    uVar = uVar3;
                                    accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                                }
                                bundle = null;
                                yVar.a(i7, eVar, yVar.A, null);
                            } else {
                                bundle = null;
                                uVar = uVar3;
                            }
                            iD2 = yVar.z.d(i7);
                            if (iD2 != -1) {
                                eVar.E(cVarV);
                                yVar.a(i7, eVar, yVar.B, bundle);
                            }
                            str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                            if (str3 != null) {
                                eVar.n(str3);
                            }
                            eVar2 = eVar;
                        }
                    } else {
                        accessibilityManager = accessibilityManager2;
                    }
                    a1Var2 = a1Var;
                    accessibilityNodeInfoObtain.setPackageName(uVar3.getContext().getPackageName());
                    accessibilityNodeInfoObtain.setImportantForAccessibility(androidx.compose.ui.semantics.o.g(tVar7));
                    if (i3 >= 34) {
                        zA = androidx.compose.foundation.text.input.internal.k.a(accessibilityManager);
                    } else {
                        zA = true;
                    }
                    listJ = androidx.compose.ui.semantics.t.j(4, tVar7);
                    size = listJ.size();
                    z = zA;
                    i4 = 0;
                    i5 = 0;
                    while (true) {
                        accessibilityNodeInfo = eVar.f9883a;
                        if (i5 < size) {
                            break;
                            break;
                        }
                        int i311113 = size;
                        tVar5 = (androidx.compose.ui.semantics.t) listJ.get(i5);
                        List list10 = listJ;
                        pVarJ = yVar2.j();
                        int i311114 = i5;
                        i30 = tVar5.f8250f;
                        if (pVarJ.a(i30)) {
                            cVar2 = uVar3.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(tVar5.f8247c);
                            if (i30 != -1) {
                                if (cVar2 != null) {
                                    accessibilityNodeInfoObtain.addChild(cVar2);
                                } else {
                                    uVar2 = (androidx.compose.ui.semantics.u) yVar2.j().b(i30);
                                    if (uVar2 != null) {
                                        zE2 = false;
                                    } else {
                                        zE2 = false;
                                    }
                                    if (z) {
                                        accessibilityNodeInfo.addChild(uVar3, i30);
                                    } else {
                                        accessibilityNodeInfo.addChild(uVar3, i30);
                                    }
                                }
                                zVar.f(i30, i4);
                                i4++;
                            }
                        }
                        i5 = i311114 + 1;
                        listJ = list10;
                        size = i311113;
                    }
                    if (i2 == yVar2.f8167h) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        eVar.b(androidx.core.view.accessibility.b.f9872h);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        eVar.b(androidx.core.view.accessibility.b.f9871g);
                    }
                    hVarG = m1.g(tVar7);
                    if (hVarG != null) {
                        fontFamilyResolver = uVar3.getFontFamilyResolver();
                        density = uVar3.getDensity();
                        cVar = yVar2.C;
                        String str11111 = hVarG.b;
                        list4 = hVarG.f8469a;
                        spannableString2 = new SpannableString(str11111);
                        arrayList4 = hVarG.f8470c;
                        if (arrayList4 != null) {
                            size13 = arrayList4.size();
                            i23 = 0;
                            while (i23 < size13) {
                                int i311115 = size13;
                                androidx.compose.ui.text.f fVar11112 = (androidx.compose.ui.text.f) arrayList4.get(i23);
                                ArrayList arrayList12 = arrayList4;
                                androidx.compose.ui.text.s0 s0Var6 = (androidx.compose.ui.text.s0) fVar11112.f8400a;
                                i24 = fVar11112.b;
                                i25 = fVar11112.f8401c;
                                int i311116 = i23;
                                s0VarA = androidx.compose.ui.text.s0.a(s0Var6, 0L, 0L, null, null, 0L, null, 65503);
                                androidx.compose.ui.text.style.n nVar9 = s0VarA.f8633a;
                                oVar = s0VarA.f8641j;
                                androidx.compose.ui.semantics.k kVar110 = kVar;
                                kVar4 = s0VarA.f8644m;
                                androidx.compose.ui.semantics.t tVar13 = tVar7;
                                iVar = s0VarA.f8637f;
                                Resources resources13 = resources;
                                pVar = s0VarA.f8635d;
                                androidx.collection.p0 p0Var9 = p0Var;
                                AccessibilityNodeInfo accessibilityNodeInfo11 = accessibilityNodeInfoObtain;
                                kotlin.jvm.internal.u.b0(spannableString2, nVar9.b(), i24, i25);
                                spannableString4 = spannableString2;
                                kotlin.jvm.internal.u.c0(spannableString4, s0VarA.b, density, i24, i25);
                                tVar4 = s0VarA.f8634c;
                                if (tVar4 == null) {
                                    if (tVar4 == null) {
                                        tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                    }
                                    if (pVar != null) {
                                        i26 = pVar.f8446a;
                                    } else {
                                        i26 = 0;
                                    }
                                    StyleSpan styleSpan10 = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                    i27 = 33;
                                    spannableString4.setSpan(styleSpan10, i24, i25, 33);
                                } else {
                                    if (tVar4 == null) {
                                        tVar4 = androidx.compose.ui.text.font.t.f8453g;
                                    }
                                    if (pVar != null) {
                                        i26 = pVar.f8446a;
                                    } else {
                                        i26 = 0;
                                    }
                                    StyleSpan styleSpan11 = new StyleSpan(in.swiggy.android.instamart_widgets.di.b.C(tVar4, i26));
                                    i27 = 33;
                                    spannableString4.setSpan(styleSpan11, i24, i25, 33);
                                }
                                if (iVar == null) {
                                    if (iVar instanceof androidx.compose.ui.text.font.v) {
                                        spannableString4.setSpan(new TypefaceSpan(((androidx.compose.ui.text.font.v) iVar).f8462f), i24, i25, i27);
                                    } else if (Build.VERSION.SDK_INT >= 28) {
                                        qVar = s0VarA.f8636e;
                                        if (qVar != null) {
                                            i29 = qVar.f8447a;
                                        } else {
                                            i29 = Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
                                        }
                                        Object value6 = ((androidx.compose.ui.text.font.k) fontFamilyResolver).b(iVar, androidx.compose.ui.text.font.t.f8453g, 0, i29).getValue();
                                        value6.getClass();
                                        i27 = 33;
                                        spannableString4.setSpan(androidx.compose.foundation.text.contextmenu.internal.z.r((Typeface) value6), i24, i25, 33);
                                    } else {
                                        i27 = 33;
                                    }
                                }
                                if (kVar4 != null) {
                                    i28 = kVar4.f8662a;
                                    if ((i28 | 1) == i28) {
                                        spannableString4.setSpan(new UnderlineSpan(), i24, i25, i27);
                                    }
                                    if ((i28 | 2) == i28) {
                                        spannableString4.setSpan(new StrikethroughSpan(), i24, i25, i27);
                                    }
                                }
                                if (oVar != null) {
                                    spannableString4.setSpan(new ScaleXSpan(oVar.f8666a), i24, i25, i27);
                                }
                                bVar3 = s0VarA.f8642k;
                                if (bVar3 != null) {
                                    spannableString4.setSpan(coil3.network.g.H(bVar3), i24, i25, i27);
                                }
                                j2 = s0VarA.f8643l;
                                if (j2 != 16) {
                                    spannableString4.setSpan(new BackgroundColorSpan(androidx.compose.ui.graphics.i0.o(j2)), i24, i25, i27);
                                }
                                i23 = i311116 + 1;
                                spannableString2 = spannableString4;
                                accessibilityNodeInfo = accessibilityNodeInfo;
                                size13 = i311115;
                                arrayList4 = arrayList12;
                                kVar = kVar110;
                                tVar7 = tVar13;
                                resources = resources13;
                                accessibilityNodeInfoObtain = accessibilityNodeInfo11;
                                p0Var = p0Var9;
                            }
                        }
                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                        tVar = tVar7;
                        kVar2 = kVar;
                        p0Var2 = p0Var;
                        accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                        spannableString3 = spannableString2;
                        resources2 = resources;
                        int length11 = str11111.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size12 = list4.size();
                            while (i22 < size12) {
                                Object obj12 = list4.get(i22);
                                fVar5 = (androidx.compose.ui.text.f) obj12;
                                if (!(fVar5.f8400a instanceof androidx.compose.ui.text.e1)) {
                                }
                            }
                        } else {
                            arrayList5 = EmptyList.f87280a;
                        }
                        arrayList5.getClass();
                        size8 = ((Collection) arrayList5).size();
                        while (i16 < size8) {
                            androidx.compose.ui.text.f fVar11113 = (androidx.compose.ui.text.f) arrayList5.get(i16);
                            spannableString3.setSpan(coil3.svg.internal.a.V((androidx.compose.ui.text.e1) fVar11113.f8400a), fVar11113.b, fVar11113.f8401c, 33);
                        }
                        int length12 = str11111.length();
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size11 = list4.size();
                            while (i21 < size11) {
                                Object obj13 = list4.get(i21);
                                fVar4 = (androidx.compose.ui.text.f) obj13;
                                if (!(fVar4.f8400a instanceof androidx.compose.ui.text.d1)) {
                                }
                            }
                        } else {
                            arrayList6 = EmptyList.f87280a;
                        }
                        arrayList6.getClass();
                        size9 = ((Collection) arrayList6).size();
                        while (i17 < size9) {
                            androidx.compose.ui.text.f fVar11114 = (androidx.compose.ui.text.f) arrayList6.get(i17);
                            d1Var = (androidx.compose.ui.text.d1) fVar11114.f8400a;
                            int i311117 = fVar11114.b;
                            int i311118 = fVar11114.f8401c;
                            weakHashMap2 = (WeakHashMap) cVar.b;
                            uRLSpan = weakHashMap2.get(d1Var);
                            if (uRLSpan == null) {
                                uRLSpan = new URLSpan(d1Var.a());
                                weakHashMap2.put(d1Var, uRLSpan);
                            }
                            spannableString3.setSpan((URLSpan) uRLSpan, i311117, i311118, 33);
                        }
                        listA = hVarG.a(str11111.length());
                        size10 = listA.size();
                        while (i18 < size10) {
                            fVar3 = (androidx.compose.ui.text.f) listA.get(i18);
                            i19 = fVar3.b;
                            obj = fVar3.f8400a;
                            i20 = fVar3.f8401c;
                            if (i19 != i20) {
                                vVar = (androidx.compose.ui.text.v) obj;
                                if (vVar instanceof androidx.compose.ui.text.u) {
                                    weakHashMap = (WeakHashMap) cVar.f16242d;
                                    gVar = weakHashMap.get(fVar3);
                                    if (gVar == null) {
                                        gVar = new androidx.compose.ui.text.platform.g(vVar);
                                        weakHashMap.put(fVar3, gVar);
                                    }
                                    spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) cVar.f16242d;
                                    gVar = weakHashMap.get(fVar3);
                                    if (gVar == null) {
                                        gVar = new androidx.compose.ui.text.platform.g(vVar);
                                        weakHashMap.put(fVar3, gVar);
                                    }
                                    spannableString3.setSpan((ClickableSpan) gVar, i19, i20, 33);
                                }
                            }
                        }
                        spannableString = (SpannableString) y.G(spannableString3);
                    } else {
                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                        tVar = tVar7;
                        kVar2 = kVar;
                        p0Var2 = p0Var;
                        accessibilityNodeInfo3 = accessibilityNodeInfoObtain;
                        zVar = zVar;
                        resources2 = resources;
                        spannableString = null;
                    }
                    eVar.B(spannableString);
                    a0Var2 = androidx.compose.ui.semantics.w.M;
                    p0Var3 = p0Var2;
                    if (p0Var3.c(a0Var2)) {
                        accessibilityNodeInfo5 = accessibilityNodeInfo3;
                        accessibilityNodeInfo5.setContentInvalid(true);
                        accessibilityNodeInfo4 = accessibilityNodeInfo2;
                        accessibilityNodeInfo4.setError((CharSequence) androidx.compose.ui.semantics.o.e(nVar, a0Var2));
                    } else {
                        accessibilityNodeInfo4 = accessibilityNodeInfo2;
                        accessibilityNodeInfo5 = accessibilityNodeInfo3;
                    }
                    tVar2 = tVar;
                    Resources resources14 = resources2;
                    strF = m1.f(tVar2, resources14);
                    if (Build.VERSION.SDK_INT >= 30) {
                        androidx.core.view.i.c(accessibilityNodeInfo4, strF);
                    } else {
                        accessibilityNodeInfo4.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strF);
                    }
                    eVar.m(m1.e(tVar2));
                    toggleableState = (ToggleableState) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.K);
                    if (toggleableState != null) {
                        if (toggleableState == ToggleableState.On) {
                            accessibilityNodeInfo4.setChecked(true);
                        } else if (toggleableState == ToggleableState.Off) {
                            accessibilityNodeInfo4.setChecked(false);
                        }
                    }
                    bool = (Boolean) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J);
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                        if (kVar2 == null) {
                            kVar3 = kVar2;
                            i6 = 4;
                        } else {
                            kVar3 = kVar2;
                            i6 = 4;
                            if (kVar3.f8227a == 4) {
                                eVar.z(zBooleanValue2);
                            }
                        }
                        accessibilityNodeInfo4.setChecked(zBooleanValue2);
                    } else {
                        kVar3 = kVar2;
                        i6 = 4;
                    }
                    if (nVar.f8242c) {
                        list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                        if (list != null) {
                            str = (String) CollectionsKt.firstOrNull(list);
                        } else {
                            str = null;
                        }
                        eVar.r(str);
                    } else {
                        list = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                        if (list != null) {
                            str = (String) CollectionsKt.firstOrNull(list);
                        } else {
                            str = null;
                        }
                        eVar.r(str);
                    }
                    str2 = (String) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.A);
                    if (str2 != null) {
                        tVarL3 = tVar2;
                        while (true) {
                            if (tVarL3 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            nVar3 = tVarL3.f8248d;
                            a0Var7 = androidx.compose.ui.semantics.x.f8267a;
                            if (nVar3.f8241a.c(a0Var7)) {
                                zBooleanValue = ((Boolean) nVar3.c(a0Var7)).booleanValue();
                                break;
                            }
                            tVarL3 = tVarL3.l();
                        }
                        if (zBooleanValue) {
                            accessibilityNodeInfo5.setViewIdResourceName(str2);
                        }
                    }
                    if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8261h)) != null) {
                        eVar.t(true);
                    }
                    if (((Unit) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8262i)) != null) {
                        eVar.C();
                    }
                    i7 = i2;
                    if (i7 != -1) {
                        iD3 = zVar.d(tVar2.f8250f);
                        if (iD3 != -1) {
                            accessibilityNodeInfo5.setDrawingOrder(iD3);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    accessibilityNodeInfo5.setPassword(p0Var3.c(androidx.compose.ui.semantics.w.L));
                    Object objE6 = androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.O);
                    bool2 = Boolean.TRUE;
                    accessibilityNodeInfo5.setEditable(Intrinsics.e(objE6, bool2));
                    num = (Integer) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.P);
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    accessibilityNodeInfo4.setMaxTextLength(iIntValue2);
                    eVar.s(m1.a(tVar2));
                    a0Var3 = androidx.compose.ui.semantics.w.f8265l;
                    accessibilityNodeInfo4.setFocusable(p0Var3.c(a0Var3));
                    if (accessibilityNodeInfo5.isFocusable()) {
                        accessibilityNodeInfo4.setFocused(((Boolean) nVar.c(a0Var3)).booleanValue());
                        if (accessibilityNodeInfo5.isFocused()) {
                            i8 = 2;
                            eVar.a(2);
                            yVar = yVar2;
                            yVar.f8168i = i7;
                        } else {
                            yVar = yVar2;
                            i8 = 2;
                            z2 = true;
                            eVar.a(1);
                        }
                        accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                        if (tVar2.o()) {
                            tVarL2 = tVar2.l();
                            tVarL2.getClass();
                        } else {
                            tVarL2 = tVar2;
                        }
                        if (tVarL2.n().f()) {
                            accessibilityNodeInfo4.setVisibleToUser(false);
                        }
                        hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                        if (hVar != null) {
                            i15 = hVar.f8221a;
                            if (i15 == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (z17) {
                                if (i15 == 1) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                if (!z18) {
                                    i8 = 1;
                                }
                            } else {
                                i8 = 1;
                            }
                            accessibilityNodeInfo5.setLiveRegion(i8);
                        }
                        eVar.o(false);
                        aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                        if (aVar != null) {
                            boolean zE14 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                            if (kVar3 == null) {
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            if (z13) {
                                z14 = true;
                            } else {
                                if (kVar3 == null) {
                                    z16 = false;
                                } else {
                                    z16 = true;
                                }
                                if (z16) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                            }
                            if (z14) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            eVar.o(z15);
                            if (m1.a(tVar2)) {
                                eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                            }
                        }
                        accessibilityNodeInfo4.setLongClickable(false);
                        aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                        if (aVar2 != null) {
                            accessibilityNodeInfo4.setLongClickable(true);
                            if (m1.a(tVar2)) {
                                eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                            }
                        }
                        aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                        if (aVar3 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                        }
                        if (m1.a(tVar2)) {
                            aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                            if (aVar13 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                            }
                            aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                            if (aVar14 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                            }
                            aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                            if (aVar15 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                            }
                            aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                            if (aVar16 != null) {
                                primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                                }
                            }
                        }
                        strK = y.k(tVar2);
                        if (strK != null) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (!z3) {
                            accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                            aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                            if (aVar12 != null) {
                                str5 = aVar12.f8214a;
                            } else {
                                str5 = null;
                            }
                            eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                            eVar.a(256);
                            eVar.a(512);
                            accessibilityNodeInfo4.setMovementGranularities(11);
                            list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                            if (list3 != null) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                    f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                    if (f0VarD != null) {
                                        nVarX = f0VarD.x();
                                        if (nVarX != null) {
                                            zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                        } else {
                                            zE = false;
                                        }
                                        if (zE) {
                                        }
                                    }
                                } else {
                                    f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                    if (f0VarD != null) {
                                        nVarX = f0VarD.x();
                                        if (nVarX != null) {
                                            zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                        } else {
                                            zE = false;
                                        }
                                        if (zE) {
                                        }
                                    }
                                }
                                if (!z12) {
                                    accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                                }
                            }
                        }
                        if (Build.VERSION.SDK_INT >= 26) {
                            arrayList3 = new ArrayList();
                            arrayList3.add("androidx.compose.ui.semantics.id");
                            charSequenceH = eVar.h();
                            if (charSequenceH != null) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (!z10) {
                                arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                            }
                            if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                                arrayList3.add("androidx.compose.ui.semantics.testTag");
                            }
                            if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                                arrayList3.add("androidx.compose.ui.semantics.shapeType");
                                arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                                arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                                arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                            }
                            eVar.k(arrayList3);
                        }
                        jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                        if (jVar != null) {
                            f2 = jVar.f8226a;
                            fVar2 = jVar.b;
                            a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                            if (p0Var3.c(a0Var6)) {
                                eVar.n("android.widget.SeekBar");
                            } else {
                                eVar.n("android.widget.ProgressBar");
                            }
                            if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                                accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                            }
                            if (p0Var3.c(a0Var6)) {
                                fFloatValue = ((Number) fVar2.a()).floatValue();
                                fFloatValue2 = ((Number) fVar2.b()).floatValue();
                                if (fFloatValue < fFloatValue2) {
                                    fFloatValue = fFloatValue2;
                                }
                                if (f2 < fFloatValue) {
                                    eVar.b(androidx.core.view.accessibility.b.f9873i);
                                }
                                fFloatValue3 = ((Number) fVar2.b()).floatValue();
                                fFloatValue4 = ((Number) fVar2.a()).floatValue();
                                if (fFloatValue3 > fFloatValue4) {
                                    fFloatValue3 = fFloatValue4;
                                }
                                if (f2 > fFloatValue3) {
                                    eVar.b(androidx.core.view.accessibility.b.f9874j);
                                }
                            }
                        }
                        if (m1.a(tVar2)) {
                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                        }
                        dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                        if (dVar != null) {
                            eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                        } else {
                            arrayList = new ArrayList();
                            if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                                listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                                size4 = listJ2.size();
                                while (i9 < size4) {
                                    tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                    if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                        arrayList.add(tVar3);
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                                if (zH) {
                                    size2 = 1;
                                } else {
                                    size2 = arrayList.size();
                                }
                                if (zH) {
                                    size3 = arrayList.size();
                                } else {
                                    size3 = 1;
                                }
                                eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                            }
                        }
                        com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                        lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                        androidx.compose.ui.semantics.a aVar117 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                        if (lVar != null) {
                            if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            if (!z7) {
                                eVar.n("android.widget.HorizontalScrollView");
                            }
                            if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                eVar.y(true);
                            }
                            if (m1.a(tVar2)) {
                                if (y.q(lVar)) {
                                    eVar.b(androidx.core.view.accessibility.b.f9873i);
                                    if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    if (z9) {
                                        bVar2 = androidx.core.view.accessibility.b.q;
                                    } else {
                                        bVar2 = androidx.core.view.accessibility.b.o;
                                    }
                                    eVar.b(bVar2);
                                }
                                if (y.p(lVar)) {
                                    eVar.b(androidx.core.view.accessibility.b.f9874j);
                                    if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        bVar = androidx.core.view.accessibility.b.o;
                                    } else {
                                        bVar = androidx.core.view.accessibility.b.q;
                                    }
                                    eVar.b(bVar);
                                }
                            }
                        }
                        lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                        if (lVar2 != null) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (Build.VERSION.SDK_INT >= 29) {
                            nVar2 = tVar2.f8248d;
                            androidx.compose.ui.semantics.k kVar111 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                            if (m1.a(tVar2)) {
                                aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                                if (aVar7 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                                }
                                aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                                if (aVar8 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                                }
                                aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                                if (aVar9 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                                }
                                aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                                if (aVar10 != null) {
                                    eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                                }
                            }
                        }
                        eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                        if (m1.a(tVar2)) {
                            aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                            if (aVar4 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                            }
                            aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                            if (aVar5 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                            }
                            aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                            if (aVar6 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                            }
                            a0Var4 = androidx.compose.ui.semantics.m.x;
                            if (p0Var3.c(a0Var4)) {
                                list2 = (List) nVar.c(a0Var4);
                                if (list2.size() < a0Var.b) {
                                    defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                    return null;
                                }
                                a1Var3 = new androidx.collection.a1(0);
                                h0VarA = androidx.collection.t0.a();
                                a1Var4 = a1Var2;
                                if (a1Var4.f2099a) {
                                    androidx.collection.b1.a(a1Var4);
                                }
                                if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                    z5 = z4;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                    a0Var5 = new androidx.collection.a0();
                                    iArr = a0Var.f2098a;
                                    i12 = a0Var.b;
                                    while (i10 < i12) {
                                        a0Var5.a(iArr[i10]);
                                    }
                                    arrayList2 = new ArrayList();
                                    size6 = list2.size();
                                    i13 = 0;
                                    while (i13 < size6) {
                                        fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                        h0Var.getClass();
                                        int i311119 = size6;
                                        str4 = fVar.f8220a;
                                        if (h0Var.d(str4) >= 0) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                            int iE11 = h0Var.e(str4);
                                            a1Var3.d(iE11, str4);
                                            h0VarA.h(iE11, str4);
                                            a0Var5.e(iE11);
                                            eVar.b(new androidx.core.view.accessibility.b(iE11, str4));
                                        } else {
                                            arrayList2.add(fVar);
                                        }
                                        i13++;
                                        size6 = i311119;
                                        h0Var = h0Var;
                                    }
                                    size7 = arrayList2.size();
                                    while (i14 < size7) {
                                        androidx.compose.ui.semantics.f fVar11115 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                        int iC111 = a0Var5.c(i14);
                                        String str11112 = fVar11115.f8220a;
                                        a1Var3.d(iC111, str11112);
                                        h0VarA.h(iC111, str11112);
                                        eVar.b(new androidx.core.view.accessibility.b(iC111, str11112));
                                    }
                                } else {
                                    size5 = list2.size();
                                    while (i11 < size5) {
                                        androidx.compose.ui.semantics.f fVar11116 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                        int iC112 = a0Var.c(i11);
                                        String str11113 = fVar11116.f8220a;
                                        String str11114 = fVar11116.f8220a;
                                        a1Var3.d(iC112, str11113);
                                        h0VarA.h(iC112, str11114);
                                        eVar.b(new androidx.core.view.accessibility.b(iC112, str11114));
                                    }
                                }
                                yVar.o.d(i7, a1Var3);
                                a1Var4.d(i7, h0VarA);
                            }
                        }
                        eVar.x(m1.b(tVar2, resources14));
                        iD = yVar.y.d(i7);
                        if (iD != -1) {
                            cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                            if (cVarV2 != null) {
                                accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                                uVar = uVar3;
                            } else {
                                uVar = uVar3;
                                accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                            }
                            bundle = null;
                            yVar.a(i7, eVar, yVar.A, null);
                        } else {
                            bundle = null;
                            uVar = uVar3;
                        }
                        iD2 = yVar.z.d(i7);
                        if (iD2 != -1) {
                            eVar.E(cVarV);
                            yVar.a(i7, eVar, yVar.B, bundle);
                        }
                        str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                        if (str3 != null) {
                            eVar.n(str3);
                        }
                        eVar2 = eVar;
                    } else {
                        yVar = yVar2;
                        i8 = 2;
                    }
                    z2 = true;
                    accessibilityNodeInfo4.setVisibleToUser(androidx.compose.ui.semantics.o.f(tVar2) ^ z2);
                    if (tVar2.o()) {
                        tVarL2 = tVar2.l();
                        tVarL2.getClass();
                    } else {
                        tVarL2 = tVar2;
                    }
                    if (tVarL2.n().f()) {
                        accessibilityNodeInfo4.setVisibleToUser(false);
                    }
                    hVar = (androidx.compose.ui.semantics.h) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8264k);
                    if (hVar != null) {
                        i15 = hVar.f8221a;
                        if (i15 == 0) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            if (i15 == 1) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (!z18) {
                                i8 = 1;
                            }
                        } else {
                            i8 = 1;
                        }
                        accessibilityNodeInfo5.setLiveRegion(i8);
                    }
                    eVar.o(false);
                    aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.b);
                    if (aVar != null) {
                        boolean zE15 = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.J), bool2);
                        if (kVar3 == null) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (z13) {
                            z14 = true;
                        } else {
                            if (kVar3 == null) {
                                z16 = false;
                            } else {
                                z16 = true;
                            }
                            if (z16) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        }
                        if (z14) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        eVar.o(z15);
                        if (m1.a(tVar2)) {
                            eVar.b(new androidx.core.view.accessibility.b(16, aVar.f8214a));
                        }
                    }
                    accessibilityNodeInfo4.setLongClickable(false);
                    aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8230c);
                    if (aVar2 != null) {
                        accessibilityNodeInfo4.setLongClickable(true);
                        if (m1.a(tVar2)) {
                            eVar.b(new androidx.core.view.accessibility.b(32, aVar2.f8214a));
                        }
                    }
                    aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.q);
                    if (aVar3 != null) {
                        eVar.b(new androidx.core.view.accessibility.b(16384, aVar3.f8214a));
                    }
                    if (m1.a(tVar2)) {
                        aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8238k);
                        if (aVar13 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(2097152, aVar13.f8214a));
                        }
                        aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.p);
                        if (aVar14 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionImeEnter, aVar14.f8214a));
                        }
                        aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.r);
                        if (aVar15 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(Streams.DEFAULT_BUFFER_SIZE, aVar15.f8214a));
                        }
                        aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.s);
                        if (aVar16 != null) {
                            primaryClipDescription = uVar3.getClipboardManager().a().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                eVar.b(new androidx.core.view.accessibility.b(MessageValidator.MAX_MESSAGE_LEN, aVar16.f8214a));
                            }
                        }
                    }
                    strK = y.k(tVar2);
                    if (strK != null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        accessibilityNodeInfo5.setTextSelection(yVar.i(tVar2), yVar.h(tVar2));
                        aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8237j);
                        if (aVar12 != null) {
                            str5 = aVar12.f8214a;
                        } else {
                            str5 = null;
                        }
                        eVar.b(new androidx.core.view.accessibility.b(131072, str5));
                        eVar.a(256);
                        eVar.a(512);
                        accessibilityNodeInfo4.setMovementGranularities(11);
                        list3 = (List) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8255a);
                        if (list3 != null) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            if (p0Var3.c(androidx.compose.ui.semantics.w.G)) {
                                f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                if (f0VarD != null) {
                                    nVarX = f0VarD.x();
                                    if (nVarX != null) {
                                        zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                    } else {
                                        zE = false;
                                    }
                                    if (zE) {
                                    }
                                }
                            } else {
                                f0VarD = m1.d(tVar2.f8247c, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.b);
                                if (f0VarD != null) {
                                    nVarX = f0VarD.x();
                                    if (nVarX != null) {
                                        zE = Intrinsics.e(androidx.compose.ui.semantics.o.e(nVarX, a0Var3), bool2);
                                    } else {
                                        zE = false;
                                    }
                                    if (zE) {
                                    }
                                }
                            }
                            if (!z12) {
                                accessibilityNodeInfo4.setMovementGranularities(accessibilityNodeInfo5.getMovementGranularities() | 20);
                            }
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        arrayList3 = new ArrayList();
                        arrayList3.add("androidx.compose.ui.semantics.id");
                        charSequenceH = eVar.h();
                        if (charSequenceH != null) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (!z10) {
                            arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (p0Var3.c(androidx.compose.ui.semantics.w.A)) {
                            arrayList3.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (p0Var3.c(androidx.compose.ui.semantics.w.Q)) {
                            arrayList3.add("androidx.compose.ui.semantics.shapeType");
                            arrayList3.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList3.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList3.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        eVar.k(arrayList3);
                    }
                    jVar = (androidx.compose.ui.semantics.j) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8256c);
                    if (jVar != null) {
                        f2 = jVar.f8226a;
                        fVar2 = jVar.b;
                        a0Var6 = androidx.compose.ui.semantics.m.f8236i;
                        if (p0Var3.c(a0Var6)) {
                            eVar.n("android.widget.SeekBar");
                        } else {
                            eVar.n("android.widget.ProgressBar");
                        }
                        if (jVar != androidx.compose.ui.semantics.j.f8225c) {
                            accessibilityNodeInfo4.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fVar2.b()).floatValue(), ((Number) fVar2.a()).floatValue(), f2));
                        }
                        if (p0Var3.c(a0Var6)) {
                            fFloatValue = ((Number) fVar2.a()).floatValue();
                            fFloatValue2 = ((Number) fVar2.b()).floatValue();
                            if (fFloatValue < fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f2 < fFloatValue) {
                                eVar.b(androidx.core.view.accessibility.b.f9873i);
                            }
                            fFloatValue3 = ((Number) fVar2.b()).floatValue();
                            fFloatValue4 = ((Number) fVar2.a()).floatValue();
                            if (fFloatValue3 > fFloatValue4) {
                                fFloatValue3 = fFloatValue4;
                            }
                            if (f2 > fFloatValue3) {
                                eVar.b(androidx.core.view.accessibility.b.f9874j);
                            }
                        }
                    }
                    if (m1.a(tVar2)) {
                        eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionSetProgress, aVar11.f8214a));
                    }
                    dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f);
                    if (dVar != null) {
                        eVar.p(androidx.core.view.accessibility.d.a(dVar.f8219a, dVar.b, 0));
                    } else {
                        arrayList = new ArrayList();
                        if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8258e) != null) {
                            listJ2 = androidx.compose.ui.semantics.t.j(4, tVar2);
                            size4 = listJ2.size();
                            while (i9 < size4) {
                                tVar3 = (androidx.compose.ui.semantics.t) listJ2.get(i9);
                                if (tVar3.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                                    arrayList.add(tVar3);
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zH = com.facebook.appevents.cloudbridge.c.h(arrayList);
                            if (zH) {
                                size2 = 1;
                            } else {
                                size2 = arrayList.size();
                            }
                            if (zH) {
                                size3 = arrayList.size();
                            } else {
                                size3 = 1;
                            }
                            eVar.p(androidx.core.view.accessibility.d.a(size2, size3, 0));
                        }
                    }
                    com.facebook.appevents.cloudbridge.c.a0(tVar2, eVar);
                    lVar = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.v);
                    androidx.compose.ui.semantics.a aVar118 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8231d);
                    if (lVar != null) {
                        if (androidx.compose.ui.semantics.o.e(tVar2.k(), androidx.compose.ui.semantics.w.f8259f) == null) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (!z7) {
                            eVar.n("android.widget.HorizontalScrollView");
                        }
                        if (((Number) lVar.b.invoke()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            eVar.y(true);
                        }
                        if (m1.a(tVar2)) {
                            if (y.q(lVar)) {
                                eVar.b(androidx.core.view.accessibility.b.f9873i);
                                if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (z9) {
                                    bVar2 = androidx.core.view.accessibility.b.q;
                                } else {
                                    bVar2 = androidx.core.view.accessibility.b.o;
                                }
                                eVar.b(bVar2);
                            }
                            if (y.p(lVar)) {
                                eVar.b(androidx.core.view.accessibility.b.f9874j);
                                if (tVar2.f8247c.A == LayoutDirection.Rtl) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    bVar = androidx.core.view.accessibility.b.o;
                                } else {
                                    bVar = androidx.core.view.accessibility.b.q;
                                }
                                eVar.b(bVar);
                            }
                        }
                    }
                    lVar2 = (androidx.compose.ui.semantics.l) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.w);
                    if (lVar2 != null) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        nVar2 = tVar2.f8248d;
                        androidx.compose.ui.semantics.k kVar112 = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.w.z);
                        if (m1.a(tVar2)) {
                            aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.y);
                            if (aVar7 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, aVar7.f8214a));
                            }
                            aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.A);
                            if (aVar8 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, aVar8.f8214a));
                            }
                            aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.z);
                            if (aVar9 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageLeft, aVar9.f8214a));
                            }
                            aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar2, androidx.compose.ui.semantics.m.B);
                            if (aVar10 != null) {
                                eVar.b(new androidx.core.view.accessibility.b(R.id.accessibilityActionPageRight, aVar10.f8214a));
                            }
                        }
                    }
                    eVar.v((CharSequence) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.w.f8257d));
                    if (m1.a(tVar2)) {
                        aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.t);
                        if (aVar4 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(262144, aVar4.f8214a));
                        }
                        aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.u);
                        if (aVar5 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(524288, aVar5.f8214a));
                        }
                        aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.v);
                        if (aVar6 != null) {
                            eVar.b(new androidx.core.view.accessibility.b(1048576, aVar6.f8214a));
                        }
                        a0Var4 = androidx.compose.ui.semantics.m.x;
                        if (p0Var3.c(a0Var4)) {
                            list2 = (List) nVar.c(a0Var4);
                            if (list2.size() < a0Var.b) {
                                defpackage.e.f(androidx.camera.camera2.internal.l.r(new StringBuilder("Can't have more than "), a0Var.b, " custom actions for one widget"));
                                return null;
                            }
                            a1Var3 = new androidx.collection.a1(0);
                            h0VarA = androidx.collection.t0.a();
                            a1Var4 = a1Var2;
                            if (a1Var4.f2099a) {
                                androidx.collection.b1.a(a1Var4);
                            }
                            if (androidx.collection.internal.a.a(a1Var4.f2101d, i7, a1Var4.b) >= 0) {
                                z5 = z4;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                h0Var = (androidx.collection.h0) a1Var4.b(i7);
                                a0Var5 = new androidx.collection.a0();
                                iArr = a0Var.f2098a;
                                i12 = a0Var.b;
                                while (i10 < i12) {
                                    a0Var5.a(iArr[i10]);
                                }
                                arrayList2 = new ArrayList();
                                size6 = list2.size();
                                i13 = 0;
                                while (i13 < size6) {
                                    fVar = (androidx.compose.ui.semantics.f) list2.get(i13);
                                    h0Var.getClass();
                                    int i3111110 = size6;
                                    str4 = fVar.f8220a;
                                    if (h0Var.d(str4) >= 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        int iE12 = h0Var.e(str4);
                                        a1Var3.d(iE12, str4);
                                        h0VarA.h(iE12, str4);
                                        a0Var5.e(iE12);
                                        eVar.b(new androidx.core.view.accessibility.b(iE12, str4));
                                    } else {
                                        arrayList2.add(fVar);
                                    }
                                    i13++;
                                    size6 = i3111110;
                                    h0Var = h0Var;
                                }
                                size7 = arrayList2.size();
                                while (i14 < size7) {
                                    androidx.compose.ui.semantics.f fVar11117 = (androidx.compose.ui.semantics.f) arrayList2.get(i14);
                                    int iC113 = a0Var5.c(i14);
                                    String str11115 = fVar11117.f8220a;
                                    a1Var3.d(iC113, str11115);
                                    h0VarA.h(iC113, str11115);
                                    eVar.b(new androidx.core.view.accessibility.b(iC113, str11115));
                                }
                            } else {
                                size5 = list2.size();
                                while (i11 < size5) {
                                    androidx.compose.ui.semantics.f fVar11118 = (androidx.compose.ui.semantics.f) list2.get(i11);
                                    int iC114 = a0Var.c(i11);
                                    String str11116 = fVar11118.f8220a;
                                    String str11117 = fVar11118.f8220a;
                                    a1Var3.d(iC114, str11116);
                                    h0VarA.h(iC114, str11117);
                                    eVar.b(new androidx.core.view.accessibility.b(iC114, str11117));
                                }
                            }
                            yVar.o.d(i7, a1Var3);
                            a1Var4.d(i7, h0VarA);
                        }
                    }
                    eVar.x(m1.b(tVar2, resources14));
                    iD = yVar.y.d(i7);
                    if (iD != -1) {
                        cVarV2 = com.facebook.appevents.c.V(uVar3.getAndroidViewsHandler$ui(), iD);
                        if (cVarV2 != null) {
                            accessibilityNodeInfo4.setTraversalBefore(cVarV2);
                            uVar = uVar3;
                        } else {
                            uVar = uVar3;
                            accessibilityNodeInfo4.setTraversalBefore(uVar, iD);
                        }
                        bundle = null;
                        yVar.a(i7, eVar, yVar.A, null);
                    } else {
                        bundle = null;
                        uVar = uVar3;
                    }
                    iD2 = yVar.z.d(i7);
                    if (iD2 != -1) {
                        eVar.E(cVarV);
                        yVar.a(i7, eVar, yVar.B, bundle);
                    }
                    str3 = (String) androidx.compose.ui.semantics.o.e(tVar2.f8248d, androidx.compose.ui.semantics.x.b);
                    if (str3 != null) {
                        eVar.n(str3);
                    }
                    eVar2 = eVar;
                } else {
                    yVar = yVar2;
                    i7 = i2;
                    eVar2 = null;
                }
            }
        }
        if (yVar.f8171l) {
            if (i7 == yVar.f8167h) {
                yVar.f8169j = eVar2;
            }
            if (i7 == yVar.f8168i) {
                yVar.f8170k = eVar2;
            }
        }
        return eVar2;
    }

    @Override // androidx.core.view.accessibility.h
    public final androidx.core.view.accessibility.e c(int i2) {
        y yVar = this.b;
        if (i2 != 1) {
            if (i2 == 2) {
                return b(yVar.f8167h);
            }
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Unknown focus type: "));
            return null;
        }
        int i3 = yVar.f8168i;
        if (i3 == Integer.MIN_VALUE) {
            return null;
        }
        return b(i3);
    }

    /* JADX WARN: Failed to calculate best type for var: r12v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v19 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r13v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v11 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r13v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v14 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r4v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v31 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r4v32 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v32 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r8v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v10 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r8v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v11 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r8v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v12 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r8v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v16 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r8v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v9 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v9 ??, new type: float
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
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v10 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r9v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v3 ??, new type: float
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
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r9v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v5 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r9v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r9v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v8 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r9v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v9 ??, new type: float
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
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v9 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // androidx.core.view.accessibility.h
    public final boolean d(int r23, int r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instruction units count: 2116
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.v.d(int, int, android.os.Bundle):boolean");
    }
}
