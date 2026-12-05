package in.swiggy.android.compose.screen.host;

import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.LazyCacheWindow;
import in.swiggy.android.widget.dish.compose.kit.MenuCategoryHeaderKind;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderPresentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class mb {
    public static final void a(final pb pbVar, final in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.ui.q qVar, final boolean z, final Map map, final Map map2, final Function1 function1, final Function2 function2, final Function1 function3, final Function1 function4, final Function0 function0, final Function1 function5, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1724022868);
        int i3 = i2 | (i0Var.i(pbVar) ? 4 : 2) | (i0Var.i(aVar) ? 32 : 16) | 384 | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(map) ? 16384 : 8192) | (i0Var.i(map2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function1) ? 1048576 : 524288) | (i0Var.i(function2) ? 8388608 : 4194304) | (i0Var.i(function3) ? 67108864 : 33554432) | (i0Var.i(function4) ? 536870912 : 268435456);
        if (i0Var.Z(i3 & 1, ((306783379 & i3) == 306783378 && (((i0Var.i(function0) ? (char) 4 : (char) 2) | (i0Var.i(function5) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1915707487, new Function2() { // from class: in.swiggy.android.compose.screen.host.ia
                /* JADX WARN: Code duplicated, block: B:175:0x04e9  */
                /* JADX WARN: Code duplicated, block: B:178:0x04fb  */
                /* JADX WARN: Code duplicated, block: B:181:0x050a  */
                /* JADX WARN: Code duplicated, block: B:183:0x050d  */
                /* JADX WARN: Code duplicated, block: B:184:0x0516  */
                /* JADX WARN: Code duplicated, block: B:185:0x051b  */
                /* JADX WARN: Code duplicated, block: B:188:0x0582  */
                /* JADX WARN: Code duplicated, block: B:189:0x0584  */
                /* JADX WARN: Code duplicated, block: B:192:0x05a7  */
                /* JADX WARN: Code duplicated, block: B:194:0x05ae A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:195:0x05b0  */
                /* JADX WARN: Code duplicated, block: B:197:0x05b4  */
                /* JADX WARN: Code duplicated, block: B:201:0x05de  */
                /* JADX WARN: Code duplicated, block: B:202:0x05e1  */
                /* JADX WARN: Code duplicated, block: B:205:0x05ed  */
                /* JADX WARN: Code duplicated, block: B:207:0x05f4 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:208:0x05f6  */
                /* JADX WARN: Code duplicated, block: B:210:0x05fb  */
                /* JADX WARN: Code duplicated, block: B:214:0x0664  */
                /* JADX WARN: Code duplicated, block: B:217:0x0669  */
                /* JADX WARN: Code duplicated, block: B:218:0x066d  */
                /* JADX WARN: Code duplicated, block: B:222:0x069c A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:225:0x06a2  */
                /* JADX WARN: Code duplicated, block: B:228:0x06b8 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:229:0x06ba  */
                /* JADX WARN: Code duplicated, block: B:232:0x06f4 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:233:0x06f6  */
                /* JADX WARN: Code duplicated, block: B:238:0x0734 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:241:0x073c  */
                /* JADX WARN: Code duplicated, block: B:244:0x076a A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:247:0x0770  */
                /* JADX WARN: Code duplicated, block: B:250:0x079d A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:251:0x079f  */
                /* JADX WARN: Code duplicated, block: B:254:0x07c0 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:255:0x07c2  */
                /* JADX WARN: Code duplicated, block: B:258:0x07ec A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:259:0x07ee  */
                /* JADX WARN: Code duplicated, block: B:25:0x013b  */
                /* JADX WARN: Code duplicated, block: B:262:0x0820 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:263:0x0822  */
                /* JADX WARN: Code duplicated, block: B:268:0x0863 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:269:0x0865  */
                /* JADX WARN: Code duplicated, block: B:272:0x087d  */
                /* JADX WARN: Code duplicated, block: B:275:0x0889  */
                /* JADX WARN: Code duplicated, block: B:278:0x0894 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:281:0x0899  */
                /* JADX WARN: Code duplicated, block: B:284:0x08b1  */
                /* JADX WARN: Code duplicated, block: B:287:0x08bd  */
                /* JADX WARN: Code duplicated, block: B:290:0x08c8 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:291:0x08ca  */
                /* JADX WARN: Code duplicated, block: B:294:0x08fc  */
                /* JADX WARN: Code duplicated, block: B:297:0x0919 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:298:0x091b  */
                /* JADX WARN: Code duplicated, block: B:301:0x094d  */
                /* JADX WARN: Code duplicated, block: B:302:0x0951  */
                /* JADX WARN: Code duplicated, block: B:305:0x097e  */
                /* JADX WARN: Code duplicated, block: B:307:0x0998 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:310:0x099d  */
                /* JADX WARN: Code duplicated, block: B:313:0x09bf A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:314:0x09c1  */
                /* JADX WARN: Code duplicated, block: B:317:0x09e3 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:318:0x09e5  */
                /* JADX WARN: Code duplicated, block: B:321:0x0a07 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:322:0x0a09  */
                /* JADX WARN: Code duplicated, block: B:325:0x0a2b A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:326:0x0a2d  */
                /* JADX WARN: Code duplicated, block: B:329:0x0a4f A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:330:0x0a51  */
                /* JADX WARN: Code duplicated, block: B:333:0x0a73 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:336:0x0a79  */
                /* JADX WARN: Code duplicated, block: B:339:0x0ab3  */
                /* JADX WARN: Code duplicated, block: B:342:0x0b39  */
                /* JADX WARN: Code duplicated, block: B:345:0x0b61  */
                /* JADX WARN: Code duplicated, block: B:348:0x0b82  */
                /* JADX WARN: Code duplicated, block: B:351:0x0ba0  */
                /* JADX WARN: Code duplicated, block: B:354:0x0be6  */
                /* JADX WARN: Code duplicated, block: B:377:0x0cb3  */
                /* JADX WARN: Code duplicated, block: B:380:0x0cc4 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:386:0x0cd7  */
                /* JADX WARN: Code duplicated, block: B:388:0x0cda  */
                /* JADX WARN: Code duplicated, block: B:390:0x0ce9  */
                /* JADX WARN: Code duplicated, block: B:392:0x0cf9 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:395:0x0cfe  */
                /* JADX WARN: Code duplicated, block: B:399:0x0d2f  */
                /* JADX WARN: Code duplicated, block: B:400:0x0d3a  */
                /* JADX WARN: Code duplicated, block: B:403:0x0d4e  */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    boolean z2;
                    androidx.compose.runtime.h1 h1Var;
                    Object next;
                    int i4;
                    androidx.compose.runtime.y2 y2Var;
                    float f2;
                    in.swiggy.android.widget.menu.header.compose.kit.m1 m1Var;
                    androidx.compose.runtime.y2 y2Var2;
                    boolean z3;
                    boolean z4;
                    Function1 function6;
                    boolean zG;
                    Object objU;
                    float fN0;
                    float fN1;
                    final float f3;
                    boolean z5;
                    float f4;
                    int i5;
                    androidx.compose.animation.core.i iVarI;
                    float f5;
                    androidx.compose.runtime.y2 y2Var3;
                    boolean z6;
                    float f6;
                    int i6;
                    androidx.compose.animation.core.i iVarI2;
                    boolean z7;
                    androidx.compose.runtime.i0 i0Var2;
                    boolean zI;
                    Object objU2;
                    androidx.compose.runtime.w0 w0Var;
                    pb pbVar2;
                    androidx.compose.runtime.h1 h1Var2;
                    androidx.compose.ui.unit.d dVar;
                    boolean zI2;
                    Object objU3;
                    androidx.compose.runtime.q2 q2Var;
                    Function2 function7;
                    boolean zG2;
                    Object objU4;
                    Function1 function8;
                    boolean zH;
                    androidx.compose.runtime.q2 q2Var2;
                    Object dbVar;
                    androidx.compose.runtime.y2 y2Var4;
                    Function1 function9;
                    pb pbVar3;
                    boolean zG3;
                    Object objU5;
                    final androidx.compose.runtime.h1 h1Var3;
                    Function1 function10;
                    boolean zG4;
                    Object objU6;
                    boolean zG5;
                    Object objU7;
                    boolean zH2;
                    Object objU8;
                    androidx.compose.runtime.g1 g1Var;
                    boolean zG6;
                    Object objU9;
                    boolean zD;
                    Object objU10;
                    androidx.compose.runtime.q2 q2Var3;
                    androidx.compose.runtime.y2 y2Var5;
                    boolean zG7;
                    Object objU11;
                    boolean z8;
                    boolean zI3;
                    Object objU12;
                    int i7;
                    boolean z9;
                    boolean zI4;
                    Object objU13;
                    androidx.compose.foundation.layout.k0 k0Var;
                    Object objU14;
                    Function0 function11;
                    boolean zG8;
                    Object objU15;
                    Function0 function12;
                    pb pbVar4;
                    final pb pbVar5;
                    Object objU16;
                    Object objU17;
                    Object objU18;
                    Object objU19;
                    androidx.compose.runtime.i0 i0Var3;
                    pb pbVar6;
                    String str;
                    boolean zI5;
                    Object objU20;
                    final pb pbVar7;
                    int i8;
                    androidx.compose.animation.core.w wVar;
                    Object objU21;
                    int i9;
                    Object objU22;
                    pb pbVar8;
                    boolean zI6;
                    Object objU23;
                    boolean zI7;
                    Object objU24;
                    boolean zI8;
                    Object objU25;
                    boolean zI9;
                    Object objU26;
                    boolean zI10;
                    Object objU27;
                    boolean zI11;
                    Object objU28;
                    boolean zI12;
                    Object objU29;
                    int i10;
                    Integer numValueOf;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.animation.core.x xVar = kc.f35162c;
                    androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var4.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        pb pbVar9 = pbVar;
                        final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(pbVar9.j2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(pbVar9.l2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(pbVar9.x2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(pbVar9.X1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(pbVar9.q2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(pbVar9.t2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle(pbVar9.J2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle8 = FlowExtKt.collectAsStateWithLifecycle(pbVar9.K2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle9 = FlowExtKt.collectAsStateWithLifecycle(pbVar9.L2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle10 = FlowExtKt.collectAsStateWithLifecycle(pbVar9.v2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle11 = FlowExtKt.collectAsStateWithLifecycle(pbVar9.Y, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        final in.swiggy.android.widget.list.paging.j jVarB = in.swiggy.android.widget.list.paging.m.b(pbVar9.y1, LazyCacheWindow.Menu, null, null, null, null, i0Var4, 56, 62);
                        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle12 = FlowExtKt.collectAsStateWithLifecycle((kotlinx.coroutines.flow.p0) i0Var4.k(r7.b), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        Object[] objArr = new Object[0];
                        boolean zG9 = i0Var4.g(y2VarCollectAsStateWithLifecycle12);
                        Object objU30 = i0Var4.U();
                        androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zG9 || objU30 == w0Var2) {
                            objU30 = new r6(y2VarCollectAsStateWithLifecycle12, 4);
                            i0Var4.t0(objU30);
                        }
                        androidx.compose.runtime.h1 h1Var4 = (androidx.compose.runtime.h1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU30, i0Var4, 0);
                        if (((Boolean) h1Var4.getValue()).booleanValue() != ((Boolean) y2VarCollectAsStateWithLifecycle12.getValue()).booleanValue() && !((vf) y2VarCollectAsStateWithLifecycle.getValue()).f35810a) {
                            Boolean bool = (Boolean) y2VarCollectAsStateWithLifecycle12.getValue();
                            bool.getClass();
                            h1Var4.setValue(bool);
                            pbVar9.d4();
                        }
                        final boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.w2) pbVar9.Z1).getValue()).booleanValue();
                        final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle13 = FlowExtKt.collectAsStateWithLifecycle(jVarB.f74686d, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                        final androidx.compose.runtime.h1 h1Var5 = pbVar9.U;
                        if (((Boolean) ((androidx.compose.runtime.w2) h1Var5).getValue()).booleanValue()) {
                            z2 = true;
                        } else {
                            boolean zIsEmpty = ((kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle4.getValue()).isEmpty();
                            if (mb.c(y2VarCollectAsStateWithLifecycle13) || (zBooleanValue && zIsEmpty)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        Object objU31 = i0Var4.U();
                        if (objU31 == w0Var2) {
                            objU31 = androidx.compose.runtime.t.p(new xf());
                            i0Var4.t0(objU31);
                        }
                        androidx.compose.runtime.h1 h1Var6 = (androidx.compose.runtime.h1) objU31;
                        Object objU32 = i0Var4.U();
                        if (objU32 == w0Var2) {
                            objU32 = new t6(3, h1Var6);
                            i0Var4.t0(objU32);
                        }
                        final Function1 function13 = (Function1) objU32;
                        Object objU33 = i0Var4.U();
                        if (objU33 == w0Var2) {
                            objU33 = androidx.compose.runtime.j.p(0);
                            i0Var4.t0(objU33);
                        }
                        final androidx.compose.runtime.g1 g1Var2 = (androidx.compose.runtime.g1) objU33;
                        Object objU34 = i0Var4.U();
                        if (objU34 == w0Var2) {
                            objU34 = androidx.compose.runtime.j.p(0);
                            i0Var4.t0(objU34);
                        }
                        final androidx.compose.runtime.g1 g1Var3 = (androidx.compose.runtime.g1) objU34;
                        Object objU35 = i0Var4.U();
                        if (objU35 == w0Var2) {
                            objU35 = androidx.compose.runtime.j.p(0);
                            i0Var4.t0(objU35);
                        }
                        androidx.compose.runtime.g1 g1Var4 = (androidx.compose.runtime.g1) objU35;
                        Object objU36 = i0Var4.U();
                        if (objU36 == w0Var2) {
                            objU36 = androidx.compose.runtime.j.p(0);
                            i0Var4.t0(objU36);
                        }
                        final androidx.compose.runtime.g1 g1Var5 = (androidx.compose.runtime.g1) objU36;
                        Object objU37 = i0Var4.U();
                        if (objU37 == w0Var2) {
                            objU37 = androidx.compose.runtime.t.p(0);
                            i0Var4.t0(objU37);
                        }
                        androidx.compose.runtime.h1 h1Var7 = (androidx.compose.runtime.h1) objU37;
                        Object objU38 = i0Var4.U();
                        if (objU38 == w0Var2) {
                            objU38 = androidx.compose.runtime.j.p(0);
                            i0Var4.t0(objU38);
                        }
                        final androidx.compose.runtime.g1 g1Var6 = (androidx.compose.runtime.g1) objU38;
                        Object objU39 = i0Var4.U();
                        if (objU39 == w0Var2) {
                            objU39 = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            i0Var4.t0(objU39);
                        }
                        androidx.compose.runtime.q2 q2Var4 = (androidx.compose.runtime.q2) objU39;
                        Object objU40 = i0Var4.U();
                        if (objU40 == w0Var2) {
                            objU40 = androidx.compose.runtime.t.p(null);
                            i0Var4.t0(objU40);
                        }
                        androidx.compose.runtime.h1 h1Var8 = (androidx.compose.runtime.h1) objU40;
                        Object objU41 = i0Var4.U();
                        if (objU41 == w0Var2) {
                            objU41 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var4);
                            i0Var4.t0(objU41);
                        }
                        final kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU41;
                        androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var4.k(androidx.compose.ui.platform.i1.f8066h);
                        boolean zG10 = i0Var4.g((kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle4.getValue());
                        Object objU42 = i0Var4.U();
                        if (zG10 || objU42 == w0Var2) {
                            Iterator it = ((kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle4.getValue()).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    h1Var = h1Var6;
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                Iterator it2 = it;
                                h1Var = h1Var6;
                                if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) next).f69889a.getValue()).i(), "MenuFilterBadgeUiItem")) {
                                    break;
                                }
                                it = it2;
                                h1Var6 = h1Var;
                            }
                            objU42 = (in.swiggy.android.widget.compose.kit.h0) next;
                            i0Var4.t0(objU42);
                        } else {
                            h1Var = h1Var6;
                        }
                        final in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) objU42;
                        if (((xf) h1Var.getValue()).f35914a && mb.d(y2VarCollectAsStateWithLifecycle5)) {
                            int i11 = ((androidx.compose.runtime.s2) g1Var4).i();
                            Integer numValueOf2 = Integer.valueOf(i11);
                            if (i11 <= 0) {
                                numValueOf2 = null;
                            }
                            i4 = numValueOf2 != null ? numValueOf2.intValue() : dVar2.S(62.0f);
                        } else {
                            i4 = !mb.d(y2VarCollectAsStateWithLifecycle5) ? ((androidx.compose.runtime.s2) g1Var5).i() : 0;
                        }
                        final int i12 = i4 + (((xf) h1Var.getValue()).f35916d ? ((androidx.compose.runtime.s2) g1Var3).i() : 0) + (((xf) h1Var.getValue()).f35917e != null ? ((androidx.compose.runtime.s2) g1Var2).i() : 0);
                        androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(Integer.valueOf(i12), i0Var4);
                        androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w((kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle4.getValue(), i0Var4);
                        androidx.compose.runtime.h1 h1VarW3 = androidx.compose.runtime.t.w(((androidx.compose.runtime.w2) pbVar9.d2).getValue(), i0Var4);
                        androidx.compose.runtime.h1 h1VarW4 = androidx.compose.runtime.t.w(Boolean.valueOf(((xf) h1Var.getValue()).f35916d), i0Var4);
                        int iS = dVar2.S(120.0f) + (((d8) y2VarCollectAsStateWithLifecycle6.getValue()).f34806c - ((d8) y2VarCollectAsStateWithLifecycle6.getValue()).f34807d);
                        int iB = kotlin.math.c.b(((Number) h1Var7.getValue()).intValue() * 0.2f);
                        Integer numValueOf3 = Integer.valueOf(iS);
                        if (iS <= 0) {
                            numValueOf3 = null;
                        }
                        if (numValueOf3 != null) {
                            iB = numValueOf3.intValue();
                        }
                        int iIntValue2 = ((Number) h1Var7.getValue()).intValue() - iB;
                        if (iIntValue2 < 0) {
                            iIntValue2 = 0;
                        }
                        float f7 = iIntValue2;
                        boolean zD2 = i0Var4.d(f7) | i0Var4.h(((d8) y2VarCollectAsStateWithLifecycle6.getValue()).b);
                        Object objU43 = i0Var4.U();
                        if (zD2 || objU43 == w0Var2) {
                            y2Var = y2VarCollectAsStateWithLifecycle6;
                            objU43 = androidx.compose.runtime.t.h(new com.swiggy.android.dw.renderer.compose.d(f7, q2Var4, y2Var));
                            i0Var4.t0(objU43);
                        } else {
                            y2Var = y2VarCollectAsStateWithLifecycle6;
                        }
                        androidx.compose.runtime.y2 y2Var6 = (androidx.compose.runtime.y2) objU43;
                        androidx.compose.runtime.y2 y2Var7 = y2Var;
                        Object objU44 = i0Var4.U();
                        if (objU44 == w0Var2) {
                            objU44 = androidx.compose.runtime.t.h(new i2(q2Var4, 6));
                            i0Var4.t0(objU44);
                        }
                        androidx.compose.runtime.y2 y2Var8 = (androidx.compose.runtime.y2) objU44;
                        boolean zG11 = i0Var4.g(y2Var6);
                        Object objU45 = i0Var4.U();
                        if (zG11 || objU45 == w0Var2) {
                            objU45 = androidx.compose.runtime.t.h(new r6(y2Var6, 3));
                            i0Var4.t0(objU45);
                        }
                        androidx.compose.runtime.y2 y2Var9 = (androidx.compose.runtime.y2) objU45;
                        boolean zG12 = i0Var4.g((kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle4.getValue());
                        Object objU46 = i0Var4.U();
                        if (zG12 || objU46 == w0Var2) {
                            Iterator it3 = ((kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle4.getValue()).iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    f2 = f7;
                                    objU46 = null;
                                    break;
                                }
                                Iterator it4 = it3;
                                Object value = ((in.swiggy.android.widget.compose.kit.h0) it3.next()).f69889a.getValue();
                                f2 = f7;
                                in.swiggy.android.widget.menu.header.compose.kit.n1 n1Var = value instanceof in.swiggy.android.widget.menu.header.compose.kit.n1 ? (in.swiggy.android.widget.menu.header.compose.kit.n1) value : null;
                                objU46 = (n1Var == null || (m1Var = n1Var.f75588f) == null) ? null : m1Var.p;
                                if (objU46 != null) {
                                    break;
                                }
                                f7 = f2;
                                it3 = it4;
                            }
                            i0Var4.t0(objU46);
                        } else {
                            f2 = f7;
                        }
                        MenuHeaderPresentation menuHeaderPresentation = (MenuHeaderPresentation) objU46;
                        boolean z10 = ((vf) y2VarCollectAsStateWithLifecycle.getValue()).f35810a;
                        boolean z11 = ((d8) y2Var7.getValue()).b;
                        boolean zD3 = mb.d(y2VarCollectAsStateWithLifecycle5);
                        boolean z12 = ((xf) h1Var.getValue()).f35914a;
                        final boolean z13 = z;
                        boolean z14 = z10 || (z13 && !z11 && (!zD3 || z12 || menuHeaderPresentation == MenuHeaderPresentation.LegacyV4));
                        boolean z15 = ((androidx.compose.runtime.w2) pbVar9.c2).getValue() != null && ((kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle4.getValue()).isEmpty();
                        if (z15) {
                            y2Var2 = y2Var6;
                        } else {
                            ((vf) y2VarCollectAsStateWithLifecycle.getValue()).getClass();
                            k9 k9Var = (k9) y2VarCollectAsStateWithLifecycle7.getValue();
                            y2Var2 = y2Var6;
                            boolean z16 = ((d8) y2Var7.getValue()).b;
                            k9Var.getClass();
                            if (!z2 && !k9Var.equals(i9.f35055a) && ((k9Var instanceof h9) || !z16)) {
                                z3 = true;
                            }
                            z4 = ((k9) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof j9;
                            Boolean boolValueOf = Boolean.valueOf(z4);
                            Boolean boolValueOf2 = Boolean.valueOf(z3);
                            boolean zH3 = i0Var4.h(z4) | i0Var4.h(z3);
                            function6 = function4;
                            zG = zH3 | i0Var4.g(function6);
                            objU = i0Var4.U();
                            if (zG || objU == w0Var2) {
                                objU = new MenuComposeScreenKt$MenuComposeScreen$7$1$1(z4, z3, function6, null);
                                i0Var4.t0(objU);
                            }
                            androidx.compose.runtime.j.i(boolValueOf, boolValueOf2, (Function2) objU, i0Var4);
                            if (z3) {
                                i10 = ((androidx.compose.runtime.s2) g1Var6).i();
                                numValueOf = Integer.valueOf(i10);
                                if (i10 <= 0) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    fN0 = dVar2.n0(numValueOf.intValue());
                                } else {
                                    androidx.compose.animation.core.x xVar2 = e9.f34866a;
                                    fN0 = 84.0f;
                                }
                            } else {
                                fN0 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            i0Var4.j0(1546370905);
                            WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
                            fN1 = dVar2.n0(com.moengage.core.internal.utils.a.q(i0Var4).f3696e.e().f9753d);
                            i0Var4.s(false);
                            String strD = androidx.compose.ui.unit.g.d(fN1);
                            int i13 = com.moengage.core.internal.utils.a.q(i0Var4).f3696e.e().f9753d;
                            i0Var4.j0(468356887);
                            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(z2Var);
                            i0Var4.s(false);
                            String strJ = androidx.compose.ui.graphics.a0.j(wVar2.Q1());
                            f3 = fN0;
                            z5 = z3;
                            StringBuilder sbR = androidx.activity.a.r(i13, "screen navInsetDp=", strD, " rootInsetBottomPx=", " backgroundPrimary=");
                            sbR.append(strJ);
                            LogInstrumentation.d("MenuNavBarDebug", sbR.toString());
                            if (z5) {
                                f4 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(((f3 - fN1) + 1.0f) - 5.0f))).f8729a;
                            } else {
                                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if (((k9) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof g9) {
                                iVarI = androidx.compose.animation.core.c.g();
                            } else {
                                if (z5) {
                                    i5 = 220;
                                } else {
                                    i5 = 240;
                                }
                                iVarI = androidx.compose.animation.core.c.i(i5, 0, xVar, 2);
                            }
                            f5 = f2;
                            y2Var3 = y2Var2;
                            z6 = z14;
                            androidx.compose.runtime.y2 y2VarA = androidx.compose.animation.core.e.a(f4, iVarI, "menuFabCartOffset", i0Var4, 384, 8);
                            if (z5) {
                                f6 = 5.0f;
                            } else {
                                f6 = 16.0f;
                            }
                            if (((k9) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof g9) {
                                iVarI2 = androidx.compose.animation.core.c.g();
                            } else {
                                if (z5) {
                                    i6 = 220;
                                } else {
                                    i6 = 240;
                                }
                                iVarI2 = androidx.compose.animation.core.c.i(i6, 0, xVar, 2);
                            }
                            androidx.compose.runtime.y2 y2VarA2 = androidx.compose.animation.core.e.a(f6, iVarI2, "menuFabBottomPadding", i0Var4, 384, 8);
                            z7 = z2;
                            final boolean z17 = z15;
                            kc.g(map, map2, jVarB.b, (kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle4.getValue(), z7, z17, mb.c(y2VarCollectAsStateWithLifecycle13), i0Var4, 0);
                            i0Var2 = i0Var4;
                            zI = i0Var2.i(pbVar9) | i0Var2.g(h1VarW4) | i0Var2.g(h1VarW2) | i0Var2.g(h1VarW3) | i0Var2.g(jVarB) | i0Var2.g(h1VarW) | i0Var2.g(dVar2);
                            objU2 = i0Var2.U();
                            if (zI) {
                                w0Var = w0Var2;
                            } else {
                                w0Var = w0Var2;
                                if (objU2 == w0Var) {
                                    pbVar2 = pbVar9;
                                    h1Var2 = h1VarW;
                                    dVar = dVar2;
                                }
                                androidx.compose.runtime.j.g(i0Var2, pbVar2, (Function2) objU2);
                                zI2 = i0Var2.i(d0Var);
                                objU3 = i0Var2.U();
                                if (!zI2 || objU3 == w0Var) {
                                    q2Var = q2Var4;
                                    objU3 = new ja(d0Var, h1Var8, q2Var);
                                    i0Var2.t0(objU3);
                                } else {
                                    q2Var = q2Var4;
                                }
                                function7 = (Function2) objU3;
                                zG2 = i0Var2.g(function7);
                                objU4 = i0Var2.U();
                                if (zG2 || objU4 == w0Var) {
                                    objU4 = new ka(0, function7);
                                    i0Var2.t0(objU4);
                                }
                                function8 = (Function1) objU4;
                                zH = i0Var2.h(((d8) y2Var7.getValue()).f34805a) | i0Var2.h(((d8) y2Var7.getValue()).b) | i0Var2.d(f5) | i0Var2.g(jVarB.b);
                                Object objU47 = i0Var2.U();
                                if (!zH || objU47 == w0Var) {
                                    q2Var2 = q2Var;
                                    pb pbVar10 = pbVar2;
                                    y2Var4 = y2Var7;
                                    dbVar = new db(f5, y2Var4, q2Var2, h1Var8, function8, function7, pbVar10, jVarB);
                                    function9 = function8;
                                    pbVar3 = pbVar10;
                                    i0Var2.t0(dbVar);
                                } else {
                                    q2Var2 = q2Var;
                                    pbVar3 = pbVar2;
                                    y2Var4 = y2Var7;
                                    dbVar = objU47;
                                    function9 = function8;
                                }
                                final db dbVar2 = (db) dbVar;
                                Boolean bool2 = (Boolean) y2VarCollectAsStateWithLifecycle5.getValue();
                                bool2.getClass();
                                zG3 = i0Var2.g(y2VarCollectAsStateWithLifecycle5);
                                objU5 = i0Var2.U();
                                if (!zG3 || objU5 == w0Var) {
                                    h1Var3 = h1Var;
                                    objU5 = new MenuComposeScreenKt$MenuComposeScreen$7$3$1(h1Var3, y2VarCollectAsStateWithLifecycle5, null);
                                    i0Var2.t0(objU5);
                                } else {
                                    h1Var3 = h1Var;
                                }
                                androidx.compose.runtime.j.g(i0Var2, bool2, (Function2) objU5);
                                Boolean boolValueOf3 = Boolean.valueOf(z6);
                                function10 = function1;
                                zG4 = i0Var2.g(function10) | i0Var2.h(z6);
                                objU6 = i0Var2.U();
                                if (zG4 || objU6 == w0Var) {
                                    objU6 = new MenuComposeScreenKt$MenuComposeScreen$7$4$1(function10, z6, null);
                                    i0Var2.t0(objU6);
                                }
                                androidx.compose.runtime.j.i(boolValueOf3, function10, (Function2) objU6, i0Var2);
                                Boolean boolValueOf4 = Boolean.valueOf(((pc) y2VarCollectAsStateWithLifecycle9.getValue()).f35383c);
                                zG5 = i0Var2.g(y2VarCollectAsStateWithLifecycle9) | i0Var2.g(jVarB);
                                objU7 = i0Var2.U();
                                if (zG5 || objU7 == w0Var) {
                                    objU7 = new MenuComposeScreenKt$MenuComposeScreen$7$5$1(jVarB, y2VarCollectAsStateWithLifecycle9, null);
                                    i0Var2.t0(objU7);
                                }
                                androidx.compose.runtime.j.g(i0Var2, boolValueOf4, (Function2) objU7);
                                Boolean boolValueOf5 = Boolean.valueOf(z7);
                                zH2 = i0Var2.h(z7) | i0Var2.g(jVarB);
                                objU8 = i0Var2.U();
                                if (zH2 || objU8 == w0Var) {
                                    objU8 = new MenuComposeScreenKt$MenuComposeScreen$7$6$1(z7, jVarB, null);
                                    i0Var2.t0(objU8);
                                }
                                androidx.compose.runtime.j.g(i0Var2, boolValueOf5, (Function2) objU8);
                                g1Var = pbVar3.V;
                                Integer numValueOf4 = Integer.valueOf(((androidx.compose.runtime.s2) g1Var).i());
                                zG6 = i0Var2.g(g1Var) | i0Var2.g(jVarB);
                                objU9 = i0Var2.U();
                                if (zG6 || objU9 == w0Var) {
                                    objU9 = new MenuComposeScreenKt$MenuComposeScreen$7$7$1(jVarB, g1Var, null);
                                    i0Var2.t0(objU9);
                                }
                                androidx.compose.runtime.j.g(i0Var2, numValueOf4, (Function2) objU9);
                                Boolean boolValueOf6 = Boolean.valueOf(((d8) y2Var4.getValue()).b);
                                Float fValueOf = Float.valueOf(f5);
                                zD = i0Var2.d(f5) | i0Var2.g(function9) | i0Var2.g(y2Var4);
                                objU10 = i0Var2.U();
                                if (!zD || objU10 == w0Var) {
                                    androidx.compose.runtime.y2 y2Var10 = y2Var4;
                                    androidx.compose.runtime.q2 q2Var5 = q2Var2;
                                    MenuComposeScreenKt$MenuComposeScreen$7$8$1 menuComposeScreenKt$MenuComposeScreen$7$8$1 = new MenuComposeScreenKt$MenuComposeScreen$7$8$1(f5, function9, q2Var5, y2Var10, null);
                                    q2Var3 = q2Var5;
                                    y2Var5 = y2Var10;
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$8$1);
                                    objU10 = menuComposeScreenKt$MenuComposeScreen$7$8$1;
                                } else {
                                    y2Var5 = y2Var4;
                                    q2Var3 = q2Var2;
                                }
                                androidx.compose.runtime.j.i(boolValueOf6, fValueOf, (Function2) objU10, i0Var2);
                                Boolean boolValueOf7 = Boolean.valueOf(((vf) y2VarCollectAsStateWithLifecycle.getValue()).f35810a);
                                zG7 = i0Var2.g(y2VarCollectAsStateWithLifecycle) | i0Var2.i(pbVar3);
                                objU11 = i0Var2.U();
                                if (zG7 || objU11 == w0Var) {
                                    objU11 = new MenuComposeScreenKt$MenuComposeScreen$7$9$1(pbVar3, y2VarCollectAsStateWithLifecycle, null);
                                    i0Var2.t0(objU11);
                                }
                                androidx.compose.runtime.j.g(i0Var2, boolValueOf7, (Function2) objU11);
                                if (((d8) y2Var5.getValue()).b || ((vf) y2VarCollectAsStateWithLifecycle.getValue()).f35810a) {
                                    z8 = false;
                                } else {
                                    z8 = true;
                                }
                                zI3 = i0Var2.i(pbVar3);
                                objU12 = i0Var2.U();
                                if (!zI3 || objU12 == w0Var) {
                                    i7 = 0;
                                    objU12 = new la(pbVar3, 0);
                                    i0Var2.t0(objU12);
                                } else {
                                    i7 = 0;
                                }
                                coil3.svg.internal.a.a(z8, (Function0) objU12, i0Var2, i7, i7);
                                if (((wb) y2VarCollectAsStateWithLifecycle10.getValue()).b || ((vf) y2VarCollectAsStateWithLifecycle.getValue()).f35810a) {
                                    z9 = false;
                                } else {
                                    z9 = true;
                                }
                                zI4 = i0Var2.i(pbVar3);
                                objU13 = i0Var2.U();
                                if (zI4 || objU13 == w0Var) {
                                    objU13 = new la(pbVar3, 1);
                                    i0Var2.t0(objU13);
                                }
                                coil3.svg.internal.a.a(z9, (Function0) objU13, i0Var2, 0, 0);
                                k0Var = androidx.compose.foundation.layout.n2.f3607c;
                                i0Var2.j0(468356887);
                                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
                                i0Var2.s(false);
                                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(k0Var, wVar3.Q1(), androidx.compose.ui.graphics.i0.b);
                                objU14 = i0Var2.U();
                                if (objU14 == w0Var) {
                                    objU14 = new t6(4, h1Var7);
                                    i0Var2.t0(objU14);
                                }
                                androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(qVarD, (Function1) objU14);
                                function11 = function0;
                                zG8 = i0Var2.g(function11);
                                objU15 = i0Var2.U();
                                if (zG8 || objU15 == w0Var) {
                                    objU15 = new me(function11, 3);
                                    i0Var2.t0(objU15);
                                }
                                androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarH, function11, (PointerInputEventHandler) objU15);
                                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                int iHashCode = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarA);
                                androidx.compose.ui.node.g.N0.getClass();
                                function12 = androidx.compose.ui.node.f.b;
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function12);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                                if (((d8) y2Var5.getValue()).f34805a) {
                                    i0Var2.j0(776282841);
                                    kotlinx.coroutines.flow.e0 e0Var = pbVar3.s2;
                                    int i14 = ((d8) y2Var5.getValue()).f34806c;
                                    zI6 = i0Var2.i(pbVar3);
                                    objU23 = i0Var2.U();
                                    if (!zI6 || objU23 == w0Var) {
                                        pbVar4 = pbVar3;
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$1$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$1$1(2, pbVar4, pb.class, "onBrandPageAssetReady", "onBrandPageAssetReady(ILjava/lang/Long;)V", 0);
                                        i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$1$1);
                                        objU23 = menuComposeScreenKt$MenuComposeScreen$7$14$1$1;
                                    } else {
                                        pbVar4 = pbVar3;
                                    }
                                    Function2 function14 = (Function2) ((kotlin.reflect.f) objU23);
                                    zI7 = i0Var2.i(pbVar4);
                                    objU24 = i0Var2.U();
                                    if (zI7 || objU24 == w0Var) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$2$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$2$1(0, pbVar4, pb.class, "pauseBrandPages", "pauseBrandPages()V", 0);
                                        i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$2$1);
                                        objU24 = menuComposeScreenKt$MenuComposeScreen$7$14$2$1;
                                    }
                                    Function0 function15 = (Function0) ((kotlin.reflect.f) objU24);
                                    zI8 = i0Var2.i(pbVar4);
                                    objU25 = i0Var2.U();
                                    if (zI8 || objU25 == w0Var) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$3$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$3$1(0, pbVar4, pb.class, "resumeBrandPages", "resumeBrandPages()V", 0);
                                        i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$3$1);
                                        objU25 = menuComposeScreenKt$MenuComposeScreen$7$14$3$1;
                                    }
                                    Function0 function16 = (Function0) ((kotlin.reflect.f) objU25);
                                    zI9 = i0Var2.i(pbVar4);
                                    objU26 = i0Var2.U();
                                    if (zI9 || objU26 == w0Var) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$4$1 menuComposeScreenKt$MenuComposeScreen$7$14$4$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$4$1(0, pbVar4, pb.class, "showNextBrandPage", "showNextBrandPage()V", 0);
                                        i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$4$1);
                                        objU26 = menuComposeScreenKt$MenuComposeScreen$7$14$4$1;
                                    }
                                    Function0 function17 = (Function0) ((kotlin.reflect.f) objU26);
                                    zI10 = i0Var2.i(pbVar4);
                                    objU27 = i0Var2.U();
                                    if (zI10 || objU27 == w0Var) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$5$1 menuComposeScreenKt$MenuComposeScreen$7$14$5$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$5$1(0, pbVar4, pb.class, "showPreviousBrandPage", "showPreviousBrandPage()V", 0);
                                        i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$5$1);
                                        objU27 = menuComposeScreenKt$MenuComposeScreen$7$14$5$1;
                                    }
                                    Function0 function18 = (Function0) ((kotlin.reflect.f) objU27);
                                    zI11 = i0Var2.i(pbVar4);
                                    objU28 = i0Var2.U();
                                    if (zI11 || objU28 == w0Var) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$6$1 menuComposeScreenKt$MenuComposeScreen$7$14$6$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$6$1(0, pbVar4, pb.class, "onBackPressed", "onBackPressed()V", 0);
                                        i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$6$1);
                                        objU28 = menuComposeScreenKt$MenuComposeScreen$7$14$6$1;
                                    }
                                    Function0 function19 = (Function0) ((kotlin.reflect.f) objU28);
                                    zI12 = i0Var2.i(pbVar4);
                                    objU29 = i0Var2.U();
                                    if (zI12 || objU29 == w0Var) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$7$1 menuComposeScreenKt$MenuComposeScreen$7$14$7$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$7$1(1, pbVar4, pb.class, "onBrandPageSelected", "onBrandPageSelected(I)V", 0);
                                        i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$7$1);
                                        objU29 = menuComposeScreenKt$MenuComposeScreen$7$14$7$1;
                                    }
                                    l8.d(e0Var, y2Var3, y2Var8, i14, function14, function15, function16, function17, function18, function19, (Function1) ((kotlin.reflect.f) objU29), k0Var, i0Var2, 384);
                                    i0Var2 = i0Var2;
                                } else {
                                    pbVar4 = pbVar3;
                                    i0Var2.j0(746337895);
                                }
                                i0Var2.v();
                                androidx.compose.runtime.w1[] w1VarArr = {in.swiggy.android.widget.menu.header.compose.kit.b0.f75488a.c(y2Var9), in.swiggy.android.widget.menu.header.compose.kit.b.a().c(y2VarCollectAsStateWithLifecycle11), in.swiggy.android.widget.menu.filter.badge.compose.u.f75307a.c(in.swiggy.android.widget.menu.filter.badge.compose.u.b(i0Var2))};
                                final in.swiggy.android.widget.compose.factory.a aVar2 = aVar;
                                final Function1 function20 = function5;
                                final Function2 function21 = function2;
                                final androidx.compose.runtime.y2 y2Var11 = y2Var5;
                                pbVar5 = pbVar4;
                                final androidx.compose.runtime.q2 q2Var6 = q2Var3;
                                androidx.compose.runtime.j.b(w1VarArr, androidx.compose.runtime.internal.g.d(1600354971, new Function2() { // from class: in.swiggy.android.compose.screen.host.ua
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj3, Object obj4) {
                                        androidx.compose.ui.q qVarD3;
                                        boolean z18;
                                        androidx.compose.runtime.i0 i0Var5;
                                        androidx.compose.runtime.y2 y2Var12;
                                        boolean z19;
                                        boolean z20;
                                        boolean z21;
                                        boolean z22;
                                        boolean z23;
                                        androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                                        int iIntValue3 = ((Integer) obj4).intValue();
                                        androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar3;
                                        if (i0Var6.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                            androidx.compose.foundation.layout.k0 k0Var2 = androidx.compose.foundation.layout.n2.f3607c;
                                            Object objU48 = i0Var6.U();
                                            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                            if (objU48 == w0Var3) {
                                                objU48 = new na(q2Var6, 0);
                                                i0Var6.t0(objU48);
                                            }
                                            androidx.compose.ui.q qVarA2 = androidx.compose.ui.input.nestedscroll.d.a(androidx.compose.foundation.layout.n1.f(k0Var2, (Function1) objU48), dbVar2, null);
                                            androidx.compose.runtime.y2 y2Var13 = y2Var11;
                                            boolean z24 = ((d8) y2Var13.getValue()).f34805a;
                                            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                            if (z24) {
                                                i0Var6.j0(2038307871);
                                                i0Var6.s(false);
                                                qVarD3 = nVar;
                                            } else {
                                                i0Var6.j0(2038386766);
                                                i0Var6.j0(468356887);
                                                in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var6.k(in.swiggy.android.dls.compose.theme.i0.b);
                                                i0Var6.s(false);
                                                qVarD3 = androidx.compose.foundation.p.d(nVar, wVar4.Q1(), androidx.compose.ui.graphics.i0.b);
                                                i0Var6.s(false);
                                            }
                                            androidx.compose.ui.q qVarThen = qVarA2.then(qVarD3);
                                            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                                            androidx.compose.foundation.layout.d dVar3 = androidx.compose.foundation.layout.k.f3587c;
                                            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar3, eVar, i0Var6, 0);
                                            int iHashCode2 = Long.hashCode(i0Var6.T);
                                            androidx.compose.runtime.internal.k kVarM2 = i0Var6.m();
                                            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var6, qVarThen);
                                            androidx.compose.ui.node.g.N0.getClass();
                                            Function0 function22 = androidx.compose.ui.node.f.b;
                                            i0Var6.n0();
                                            if (i0Var6.S) {
                                                i0Var6.l(function22);
                                            } else {
                                                i0Var6.w0();
                                            }
                                            Function2 function23 = androidx.compose.ui.node.f.f7797g;
                                            androidx.compose.runtime.j.r(i0Var6, a0VarA, function23);
                                            Function2 function24 = androidx.compose.ui.node.f.f7796f;
                                            androidx.compose.runtime.j.r(i0Var6, kVarM2, function24);
                                            Integer numValueOf5 = Integer.valueOf(iHashCode2);
                                            Function2 function25 = androidx.compose.ui.node.f.f7800j;
                                            androidx.compose.runtime.j.r(i0Var6, numValueOf5, function25);
                                            Function1 function26 = androidx.compose.ui.node.f.f7801k;
                                            androidx.compose.runtime.j.q(i0Var6, function26);
                                            Function2 function27 = androidx.compose.ui.node.f.f7794d;
                                            androidx.compose.runtime.j.r(i0Var6, qVarD4, function27);
                                            boolean z25 = z13;
                                            pb pbVar11 = pbVar5;
                                            in.swiggy.android.widget.list.paging.j jVar = jVarB;
                                            in.swiggy.android.widget.compose.factory.a aVar3 = aVar2;
                                            float f8 = f3;
                                            Function1 function28 = function20;
                                            androidx.compose.runtime.y2 y2Var14 = y2VarCollectAsStateWithLifecycle13;
                                            androidx.compose.runtime.y2 y2Var15 = y2VarCollectAsStateWithLifecycle4;
                                            androidx.compose.runtime.h1 h1Var9 = h1Var5;
                                            if (z25) {
                                                i0Var6.j0(1569410164);
                                                androidx.compose.runtime.i0 i0Var7 = i0Var6;
                                                androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle14 = FlowExtKt.collectAsStateWithLifecycle(pbVar11.g2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var7, 0, 7);
                                                boolean z26 = z17;
                                                boolean z27 = zBooleanValue;
                                                androidx.compose.runtime.y2 y2Var16 = y2VarCollectAsStateWithLifecycle5;
                                                if (z26 || z27 || ((Boolean) y2Var14.getValue()).booleanValue() || ((Boolean) y2Var16.getValue()).booleanValue()) {
                                                    y2Var12 = y2Var16;
                                                    z19 = false;
                                                    i0Var7.j0(1537447645);
                                                } else {
                                                    i0Var7.j0(1569435460);
                                                    Object objU49 = i0Var7.U();
                                                    if (objU49 == w0Var3) {
                                                        objU49 = new y3(g1Var5, 2);
                                                        i0Var7.t0(objU49);
                                                    }
                                                    y2Var12 = y2Var16;
                                                    ag.c(null, (Function1) objU49, androidx.compose.runtime.internal.g.d(1950325595, new h7(1, pbVar11, y2VarCollectAsStateWithLifecycle14), i0Var7), i0Var7, 432, 1);
                                                    i0Var7 = i0Var7;
                                                    z19 = false;
                                                }
                                                i0Var7.s(z19);
                                                androidx.compose.ui.q qVarA3 = androidx.compose.foundation.layout.b0.a(nVar);
                                                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z19);
                                                int iHashCode3 = Long.hashCode(i0Var7.T);
                                                androidx.compose.runtime.internal.k kVarM3 = i0Var7.m();
                                                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var7, qVarA3);
                                                i0Var7.n0();
                                                if (i0Var7.S) {
                                                    i0Var7.l(function22);
                                                } else {
                                                    i0Var7.w0();
                                                }
                                                androidx.compose.runtime.j.r(i0Var7, z0VarD2, function23);
                                                androidx.compose.runtime.j.r(i0Var7, kVarM3, function24);
                                                androidx.activity.a.u(iHashCode3, i0Var7, function25, i0Var7, function26);
                                                androidx.compose.runtime.j.r(i0Var7, qVarD5, function27);
                                                androidx.compose.runtime.i0 i0Var8 = i0Var7;
                                                mb.e(r10, (kotlinx.collections.immutable.b) y2Var15.getValue(), jVar, ((Boolean) y2Var14.getValue()).booleanValue() || ((Boolean) ((androidx.compose.runtime.w2) h1Var9).getValue()).booleanValue(), aVar3, k0Var2, false, ((d8) y2Var13.getValue()).f34805a, !((d8) y2Var13.getValue()).f34805a, !((d8) y2Var13.getValue()).f34805a, f8, i12, function13, function28, i0Var8, 229376, 384, 64);
                                                i0Var5 = i0Var8;
                                                if (z27 || ((Boolean) y2Var14.getValue()).booleanValue()) {
                                                    z20 = false;
                                                    z21 = true;
                                                    i0Var5.j0(-1536043042);
                                                } else {
                                                    i0Var5.j0(-1501970694);
                                                    Function2 function29 = function21;
                                                    boolean zG13 = i0Var5.g(function29);
                                                    Object objU50 = i0Var5.U();
                                                    if (zG13 || objU50 == w0Var3) {
                                                        objU50 = new ka(2, function29);
                                                        i0Var5.t0(objU50);
                                                    }
                                                    androidx.compose.ui.q qVarThen2 = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.b).then(in.swiggy.android.widget.compose.kit.e.g(true, (Function1) objU50, i0Var5, 6));
                                                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar3, eVar, i0Var5, 0);
                                                    int iHashCode4 = Long.hashCode(i0Var5.T);
                                                    androidx.compose.runtime.internal.k kVarM4 = i0Var5.m();
                                                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var5, qVarThen2);
                                                    i0Var5.n0();
                                                    if (i0Var5.S) {
                                                        i0Var5.l(function22);
                                                    } else {
                                                        i0Var5.w0();
                                                    }
                                                    androidx.compose.runtime.j.r(i0Var5, a0VarA2, function23);
                                                    androidx.compose.runtime.j.r(i0Var5, kVarM4, function24);
                                                    androidx.activity.a.u(iHashCode4, i0Var5, function25, i0Var5, function26);
                                                    androidx.compose.runtime.j.r(i0Var5, qVarD6, function27);
                                                    boolean zBooleanValue2 = ((Boolean) y2Var12.getValue()).booleanValue();
                                                    androidx.compose.runtime.h1 h1Var10 = h1Var3;
                                                    if (zBooleanValue2 && ((xf) h1Var10.getValue()).f35914a) {
                                                        i0Var5.j0(-717037648);
                                                        ag.c(null, null, androidx.compose.runtime.internal.g.d(210980836, new oa(pbVar11, y2VarCollectAsStateWithLifecycle14, y2VarCollectAsStateWithLifecycle9, h1Var10), i0Var5), i0Var5, 384, 3);
                                                        i0Var5 = i0Var5;
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                        i0Var5.j0(-751919313);
                                                    }
                                                    i0Var5.s(z22);
                                                    boolean z28 = ((xf) h1Var10.getValue()).f35916d;
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var2 = h0Var;
                                                    if (!z28 || h0Var2 == null) {
                                                        if (((xf) h1Var10.getValue()).f35917e != null || (((xf) h1Var10.getValue()).f35916d && h0Var2 != null)) {
                                                            z23 = false;
                                                            i0Var5.j0(-751919313);
                                                        } else {
                                                            i0Var5.j0(-714491587);
                                                            z23 = false;
                                                            kc.h(i0Var5, 0);
                                                        }
                                                        i0Var5.s(z23);
                                                    } else {
                                                        i0Var5.j0(-715203688);
                                                        boolean z29 = ((xf) h1Var10.getValue()).f35917e == null;
                                                        Object objU51 = i0Var5.U();
                                                        if (objU51 == w0Var3) {
                                                            objU51 = new y3(g1Var3, 3);
                                                            i0Var5.t0(objU51);
                                                        }
                                                        ag.b(h0Var2, aVar3, z29, (Function1) objU51, i0Var5, 3136);
                                                        i0Var5.s(false);
                                                    }
                                                    String str2 = ((xf) h1Var10.getValue()).f35917e;
                                                    androidx.compose.runtime.y2 y2Var17 = y2VarCollectAsStateWithLifecycle;
                                                    if (str2 == null || ((vf) y2Var17.getValue()).f35810a) {
                                                        str2 = null;
                                                    }
                                                    Object objU52 = i0Var5.U();
                                                    if (objU52 == w0Var3) {
                                                        objU52 = new y3(g1Var2, 4);
                                                        i0Var5.t0(objU52);
                                                    }
                                                    kc.a(str2, (Function1) objU52, null, i0Var5, 48);
                                                    if (((Boolean) y2Var12.getValue()).booleanValue() && !((vf) y2Var17.getValue()).f35810a && ((xf) h1Var10.getValue()).f35915c) {
                                                        i0Var5.j0(-713301497);
                                                        z20 = false;
                                                        ag.d(i0Var5, 0);
                                                    } else {
                                                        z20 = false;
                                                        i0Var5.j0(-751919313);
                                                    }
                                                    i0Var5.s(z20);
                                                    z21 = true;
                                                    i0Var5.s(true);
                                                }
                                                i0Var5.s(z20);
                                                i0Var5.s(z21);
                                                i0Var5.s(z20);
                                                z18 = true;
                                            } else {
                                                i0Var6.j0(1576333239);
                                                z18 = true;
                                                mb.e(pbVar11, (kotlinx.collections.immutable.b) y2Var15.getValue(), jVar, ((Boolean) y2Var14.getValue()).booleanValue() || ((Boolean) ((androidx.compose.runtime.w2) h1Var9).getValue()).booleanValue(), aVar3, androidx.compose.foundation.layout.b0.a(nVar), false, ((d8) y2Var13.getValue()).f34805a, !((d8) y2Var13.getValue()).f34805a, !((d8) y2Var13.getValue()).f34805a, f8, 0, null, function28, i0Var6, MessageValidator.MAX_MESSAGE_LEN, 0, 6208);
                                                i0Var5 = i0Var6;
                                                i0Var5.s(false);
                                            }
                                            i0Var5.s(z18);
                                        } else {
                                            i0Var6.c0();
                                        }
                                        return Unit.f87273a;
                                    }
                                }, i0Var2), i0Var2, 56);
                                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6885h;
                                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3660a;
                                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(wVar4.a(nVar, gVar), 1.0f), fN1);
                                int i15 = androidx.compose.ui.graphics.a0.f7016l;
                                androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(qVarG, com.google.android.material.shape.e.w(), androidx.compose.ui.graphics.i0.b);
                                objU16 = i0Var2.U();
                                if (objU16 == w0Var) {
                                    objU16 = new a8(19);
                                    i0Var2.t0(objU16);
                                }
                                androidx.compose.foundation.layout.r.a(androidx.compose.ui.layout.f0.h(qVarD3, (Function1) objU16), i0Var2, 0);
                                boolean zB = mb.b(y2VarCollectAsStateWithLifecycle).b();
                                androidx.compose.ui.q qVarD4 = androidx.compose.foundation.layout.n2.d(nVar);
                                Unit unit = Unit.f87273a;
                                objU17 = i0Var2.U();
                                if (objU17 == w0Var) {
                                    objU17 = cb.f34749a;
                                    i0Var2.t0(objU17);
                                }
                                androidx.compose.ui.q qVarA2 = androidx.compose.ui.input.pointer.f0.a(qVarD4, unit, (PointerInputEventHandler) objU17);
                                androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, s0.f35545f, 2);
                                objU18 = i0Var2.U();
                                if (objU18 == w0Var) {
                                    objU18 = new a8(20);
                                    i0Var2.t0(objU18);
                                }
                                androidx.compose.animation.f0 f0VarP = androidx.compose.animation.c0.p(w1VarI, (Function1) objU18);
                                androidx.compose.animation.core.w1 w1VarI2 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, s0.f35546g, 2);
                                objU19 = i0Var2.U();
                                if (objU19 == w0Var) {
                                    objU19 = new a8(20);
                                    i0Var2.t0(objU19);
                                }
                                androidx.compose.runtime.i0 i0Var5 = i0Var2;
                                androidx.compose.animation.o.d(zB, qVarA2, f0VarP, androidx.compose.animation.c0.s(w1VarI2, (Function1) objU19), null, androidx.compose.runtime.internal.g.d(-1169567869, new za(pbVar5, aVar2, y2VarCollectAsStateWithLifecycle, y2VarCollectAsStateWithLifecycle2, y2VarCollectAsStateWithLifecycle3), i0Var2), i0Var5, 200064, 16);
                                i0Var3 = i0Var5;
                                if (!mb.b(y2VarCollectAsStateWithLifecycle).b() || mb.c(y2VarCollectAsStateWithLifecycle13)) {
                                    pbVar6 = pbVar5;
                                    i0Var3.j0(746337895);
                                } else {
                                    i0Var3.j0(788631009);
                                    wb wbVar = (wb) y2VarCollectAsStateWithLifecycle10.getValue();
                                    boolean zI13 = i0Var3.i(pbVar5);
                                    Object objU48 = i0Var3.U();
                                    if (zI13 || objU48 == w0Var) {
                                        pbVar8 = pbVar5;
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$14$1 menuComposeScreenKt$MenuComposeScreen$7$14$14$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$14$1(0, pbVar8, pb.class, "onMenuFabClick", "onMenuFabClick()V", 0);
                                        i0Var3.t0(menuComposeScreenKt$MenuComposeScreen$7$14$14$1);
                                        objU48 = menuComposeScreenKt$MenuComposeScreen$7$14$14$1;
                                    } else {
                                        pbVar8 = pbVar5;
                                    }
                                    kotlin.reflect.f fVar = (kotlin.reflect.f) objU48;
                                    boolean zI14 = i0Var3.i(pbVar8);
                                    Object objU49 = i0Var3.U();
                                    if (zI14 || objU49 == w0Var) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$15$1 menuComposeScreenKt$MenuComposeScreen$7$14$15$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$15$1(0, pbVar8, pb.class, "closeMenuFab", "closeMenuFab()V", 0);
                                        i0Var3.t0(menuComposeScreenKt$MenuComposeScreen$7$14$15$1);
                                        objU49 = menuComposeScreenKt$MenuComposeScreen$7$14$15$1;
                                    }
                                    kotlin.reflect.f fVar2 = (kotlin.reflect.f) objU49;
                                    float f8 = ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a;
                                    androidx.compose.ui.q qVarD5 = androidx.compose.foundation.layout.n2.d(nVar);
                                    Object objU50 = i0Var3.U();
                                    if (objU50 == w0Var) {
                                        objU50 = new na(q2Var6, 1);
                                        i0Var3.t0(objU50);
                                    }
                                    androidx.compose.ui.q qVarF = androidx.compose.foundation.layout.n1.f(qVarD5, (Function1) objU50);
                                    Function0 function22 = (Function0) fVar;
                                    Function0 function23 = (Function0) fVar2;
                                    final androidx.compose.ui.unit.d dVar3 = dVar;
                                    boolean zI15 = i0Var3.i(pbVar8) | i0Var3.i(d0Var) | i0Var3.g(jVarB) | i0Var3.g(h1Var2) | i0Var3.g(dVar3);
                                    Object objU51 = i0Var3.U();
                                    if (zI15 || objU51 == w0Var) {
                                        final androidx.compose.runtime.h1 h1Var9 = h1Var2;
                                        final pb pbVar11 = pbVar8;
                                        Function1 function24 = new Function1() { // from class: in.swiggy.android.compose.screen.host.ab
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                Object next2;
                                                vb vbVar = (vb) obj3;
                                                vbVar.getClass();
                                                int i16 = vbVar.f35803d;
                                                pb pbVar12 = pbVar11;
                                                in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) CollectionsKt.W(i16, (List) pbVar12.X1.f87960a.getValue());
                                                if (h0Var2 != null) {
                                                    Object value2 = h0Var2.f69889a.getValue();
                                                    in.swiggy.android.widget.dish.compose.kit.k0 k0Var2 = value2 instanceof in.swiggy.android.widget.dish.compose.kit.k0 ? (in.swiggy.android.widget.dish.compose.kit.k0) value2 : null;
                                                    if (k0Var2 != null) {
                                                        in.swiggy.android.widget.dish.compose.kit.j0 j0Var = k0Var2.f70920f;
                                                        if (j0Var.f70915m && !j0Var.n) {
                                                            h0Var2.t.invoke(in.swiggy.android.widget.dish.compose.kit.h.f70898a);
                                                        }
                                                    }
                                                }
                                                String str2 = vbVar.f35801a;
                                                kotlinx.coroutines.flow.q0 q0Var = pbVar12.u2;
                                                wb wbVar2 = (wb) q0Var.getValue();
                                                Iterator it5 = wbVar2.f35846h.iterator();
                                                do {
                                                    if (!it5.hasNext()) {
                                                        next2 = null;
                                                        break;
                                                    }
                                                    next2 = it5.next();
                                                } while (!((vb) next2).f35801a.equals(str2));
                                                vb vbVar2 = (vb) next2;
                                                if (vbVar2 != null) {
                                                    boolean zEquals = str2.equals(wbVar2.f35842d);
                                                    int i17 = wbVar2.f35843e;
                                                    if (!zEquals) {
                                                        i17 = i17 == Integer.MAX_VALUE ? 1 : i17 + 1;
                                                    }
                                                    q0Var.l(null, wb.a(wbVar2, false, false, str2, i17, s0.z(wbVar2, vbVar2), false, null, 197));
                                                    String strA4 = pbVar12.a4();
                                                    String str3 = vbVar2.b;
                                                    int iIndexOf = wbVar2.f35846h.indexOf(vbVar2) + 1;
                                                    in.swiggy.android.analytics.interfaces.a aVar3 = pbVar12.p;
                                                    aVar3.d(aVar3.f(iIndexOf, "menu", "click-menu-fab-item", str3, strA4));
                                                }
                                                kotlinx.coroutines.n.w(d0Var, null, null, new MenuComposeScreenKt$MenuComposeScreen$7$14$17$1$1(jVarB, vbVar, h1Var9, dVar3, null), 3);
                                                return Unit.f87273a;
                                            }
                                        };
                                        pbVar6 = pbVar11;
                                        i0Var3.t0(function24);
                                        objU51 = function24;
                                    } else {
                                        pbVar6 = pbVar8;
                                    }
                                    hc.g(wbVar, function22, function23, (Function1) objU51, qVarF, y2VarA, f8, function21, i0Var3, 0);
                                    i0Var3 = i0Var3;
                                }
                                i0Var3.v();
                                str = (String) y2VarCollectAsStateWithLifecycle8.getValue();
                                if (str != null || !z13 || mb.b(y2VarCollectAsStateWithLifecycle).b() || mb.c(y2VarCollectAsStateWithLifecycle13)) {
                                    str = null;
                                }
                                if (str == null) {
                                    i0Var3.j0(790093557);
                                    i0Var3.v();
                                    pbVar7 = pbVar6;
                                    i8 = 6;
                                    wVar = null;
                                } else {
                                    i0Var3.j0(790093558);
                                    zI5 = i0Var3.i(pbVar6);
                                    objU20 = i0Var3.U();
                                    if (!zI5 || objU20 == w0Var) {
                                        pbVar7 = pbVar6;
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$19$1$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1(0, pbVar7, pb.class, "onEoUnlockAnimationFinished", "onEoUnlockAnimationFinished()V", 0);
                                        i0Var3.t0(menuComposeScreenKt$MenuComposeScreen$7$14$19$1$1);
                                        objU20 = menuComposeScreenKt$MenuComposeScreen$7$14$19$1$1;
                                    } else {
                                        pbVar7 = pbVar6;
                                    }
                                    i8 = 6;
                                    wVar = null;
                                    s0.j(str, (Function0) ((kotlin.reflect.f) objU20), null, i0Var3, 6);
                                    i0Var3.v();
                                }
                                androidx.compose.ui.q qVarA3 = wVar4.a(nVar, gVar);
                                androidx.compose.animation.core.w1 w1VarI3 = androidx.compose.animation.core.c.i(220, 0, wVar, i8);
                                objU21 = i0Var3.U();
                                if (objU21 == w0Var) {
                                    i9 = 20;
                                    objU21 = new a8(20);
                                    i0Var3.t0(objU21);
                                } else {
                                    i9 = 20;
                                }
                                androidx.compose.animation.f0 f0VarP2 = androidx.compose.animation.c0.p(w1VarI3, (Function1) objU21);
                                androidx.compose.animation.core.w1 w1VarI4 = androidx.compose.animation.core.c.i(240, 0, wVar, i8);
                                objU22 = i0Var3.U();
                                if (objU22 == w0Var) {
                                    objU22 = new a8(i9);
                                    i0Var3.t0(objU22);
                                }
                                androidx.compose.animation.g0 g0VarS = androidx.compose.animation.c0.s(w1VarI4, (Function1) objU22);
                                final Function1 function25 = function3;
                                androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(2063082988, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.screen.host.bb
                                    @Override // kotlin.jvm.functions.c
                                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                        ((Integer) obj5).getClass();
                                        ((androidx.compose.animation.p) obj3).getClass();
                                        androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj4);
                                        Function2 function26 = function21;
                                        boolean zG13 = i0Var6.g(function26);
                                        Object objU52 = i0Var6.U();
                                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                        if (zG13 || objU52 == w0Var3) {
                                            objU52 = new ka(1, function26);
                                            i0Var6.t0(objU52);
                                        }
                                        androidx.compose.ui.q qVarG2 = in.swiggy.android.widget.compose.kit.e.g(true, (Function1) objU52, i0Var6, 6);
                                        k9 k9Var2 = (k9) y2VarCollectAsStateWithLifecycle7.getValue();
                                        pb pbVar12 = pbVar7;
                                        boolean zI16 = i0Var6.i(pbVar12);
                                        Object objU53 = i0Var6.U();
                                        if (zI16 || objU53 == w0Var3) {
                                            MenuComposeScreenKt$MenuComposeScreen$7$14$22$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$1$1(0, pbVar12, pb.class, "onCartFooterClick", "onCartFooterClick()V", 0);
                                            i0Var6.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1);
                                            objU53 = menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1;
                                        }
                                        Function0 function27 = (Function0) ((kotlin.reflect.f) objU53);
                                        boolean zI17 = i0Var6.i(pbVar12);
                                        Object objU54 = i0Var6.U();
                                        if (zI17 || objU54 == w0Var3) {
                                            MenuComposeScreenKt$MenuComposeScreen$7$14$22$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$2$1(0, pbVar12, pb.class, "onViewAllCartsClick", "onViewAllCartsClick()V", 0);
                                            i0Var6.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1);
                                            objU54 = menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1;
                                        }
                                        Function0 function28 = (Function0) ((kotlin.reflect.f) objU54);
                                        boolean zI18 = i0Var6.i(pbVar12);
                                        Object objU55 = i0Var6.U();
                                        if (zI18 || objU55 == w0Var3) {
                                            MenuComposeScreenKt$MenuComposeScreen$7$14$22$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$3$1(0, pbVar12, pb.class, "onCartFooterShown", "onCartFooterShown()V", 0);
                                            i0Var6.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1);
                                            objU55 = menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1;
                                        }
                                        Function0 function29 = (Function0) ((kotlin.reflect.f) objU55);
                                        boolean z18 = ((d8) y2Var11.getValue()).f34805a;
                                        Object objU56 = i0Var6.U();
                                        if (objU56 == w0Var3) {
                                            objU56 = new y3(g1Var6, 1);
                                            i0Var6.t0(objU56);
                                        }
                                        e9.b(k9Var2, function27, function28, function29, function25, z18, androidx.compose.ui.layout.f0.h(androidx.compose.ui.n.b, (Function1) objU56).then(qVarG2), i0Var6, 0);
                                        return Unit.f87273a;
                                    }
                                }, i0Var3);
                                androidx.compose.runtime.i0 i0Var6 = i0Var3;
                                androidx.compose.animation.o.d(z5, qVarA3, f0VarP2, g0VarS, null, fVarD, i0Var6, 200064, 16);
                                i0Var6.u();
                            }
                            MenuComposeScreenKt$MenuComposeScreen$7$2$1 menuComposeScreenKt$MenuComposeScreen$7$2$1 = new MenuComposeScreenKt$MenuComposeScreen$7$2$1(pbVar9, h1VarW4, h1VarW2, h1VarW3, jVarB, h1VarW, dVar2, null);
                            pbVar2 = pbVar9;
                            h1Var2 = h1VarW;
                            dVar = dVar2;
                            i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$2$1);
                            objU2 = menuComposeScreenKt$MenuComposeScreen$7$2$1;
                            androidx.compose.runtime.j.g(i0Var2, pbVar2, (Function2) objU2);
                            zI2 = i0Var2.i(d0Var);
                            objU3 = i0Var2.U();
                            if (zI2) {
                                q2Var = q2Var4;
                                objU3 = new ja(d0Var, h1Var8, q2Var);
                                i0Var2.t0(objU3);
                            } else {
                                q2Var = q2Var4;
                                objU3 = new ja(d0Var, h1Var8, q2Var);
                                i0Var2.t0(objU3);
                            }
                            function7 = (Function2) objU3;
                            zG2 = i0Var2.g(function7);
                            objU4 = i0Var2.U();
                            if (zG2) {
                                objU4 = new ka(0, function7);
                                i0Var2.t0(objU4);
                            } else {
                                objU4 = new ka(0, function7);
                                i0Var2.t0(objU4);
                            }
                            function8 = (Function1) objU4;
                            zH = i0Var2.h(((d8) y2Var7.getValue()).f34805a) | i0Var2.h(((d8) y2Var7.getValue()).b) | i0Var2.d(f5) | i0Var2.g(jVarB.b);
                            Object objU410 = i0Var2.U();
                            if (zH) {
                                q2Var2 = q2Var;
                                pb pbVar12 = pbVar2;
                                y2Var4 = y2Var7;
                                dbVar = new db(f5, y2Var4, q2Var2, h1Var8, function8, function7, pbVar12, jVarB);
                                function9 = function8;
                                pbVar3 = pbVar12;
                                i0Var2.t0(dbVar);
                            } else {
                                q2Var2 = q2Var;
                                pb pbVar13 = pbVar2;
                                y2Var4 = y2Var7;
                                dbVar = new db(f5, y2Var4, q2Var2, h1Var8, function8, function7, pbVar13, jVarB);
                                function9 = function8;
                                pbVar3 = pbVar13;
                                i0Var2.t0(dbVar);
                            }
                            final db dbVar3 = (db) dbVar;
                            Boolean bool3 = (Boolean) y2VarCollectAsStateWithLifecycle5.getValue();
                            bool3.getClass();
                            zG3 = i0Var2.g(y2VarCollectAsStateWithLifecycle5);
                            objU5 = i0Var2.U();
                            if (zG3) {
                                h1Var3 = h1Var;
                                objU5 = new MenuComposeScreenKt$MenuComposeScreen$7$3$1(h1Var3, y2VarCollectAsStateWithLifecycle5, null);
                                i0Var2.t0(objU5);
                            } else {
                                h1Var3 = h1Var;
                                objU5 = new MenuComposeScreenKt$MenuComposeScreen$7$3$1(h1Var3, y2VarCollectAsStateWithLifecycle5, null);
                                i0Var2.t0(objU5);
                            }
                            androidx.compose.runtime.j.g(i0Var2, bool3, (Function2) objU5);
                            Boolean boolValueOf8 = Boolean.valueOf(z6);
                            function10 = function1;
                            zG4 = i0Var2.g(function10) | i0Var2.h(z6);
                            objU6 = i0Var2.U();
                            if (zG4) {
                                objU6 = new MenuComposeScreenKt$MenuComposeScreen$7$4$1(function10, z6, null);
                                i0Var2.t0(objU6);
                            } else {
                                objU6 = new MenuComposeScreenKt$MenuComposeScreen$7$4$1(function10, z6, null);
                                i0Var2.t0(objU6);
                            }
                            androidx.compose.runtime.j.i(boolValueOf8, function10, (Function2) objU6, i0Var2);
                            Boolean boolValueOf9 = Boolean.valueOf(((pc) y2VarCollectAsStateWithLifecycle9.getValue()).f35383c);
                            zG5 = i0Var2.g(y2VarCollectAsStateWithLifecycle9) | i0Var2.g(jVarB);
                            objU7 = i0Var2.U();
                            if (zG5) {
                                objU7 = new MenuComposeScreenKt$MenuComposeScreen$7$5$1(jVarB, y2VarCollectAsStateWithLifecycle9, null);
                                i0Var2.t0(objU7);
                            } else {
                                objU7 = new MenuComposeScreenKt$MenuComposeScreen$7$5$1(jVarB, y2VarCollectAsStateWithLifecycle9, null);
                                i0Var2.t0(objU7);
                            }
                            androidx.compose.runtime.j.g(i0Var2, boolValueOf9, (Function2) objU7);
                            Boolean boolValueOf10 = Boolean.valueOf(z7);
                            zH2 = i0Var2.h(z7) | i0Var2.g(jVarB);
                            objU8 = i0Var2.U();
                            if (zH2) {
                                objU8 = new MenuComposeScreenKt$MenuComposeScreen$7$6$1(z7, jVarB, null);
                                i0Var2.t0(objU8);
                            } else {
                                objU8 = new MenuComposeScreenKt$MenuComposeScreen$7$6$1(z7, jVarB, null);
                                i0Var2.t0(objU8);
                            }
                            androidx.compose.runtime.j.g(i0Var2, boolValueOf10, (Function2) objU8);
                            g1Var = pbVar3.V;
                            Integer numValueOf5 = Integer.valueOf(((androidx.compose.runtime.s2) g1Var).i());
                            zG6 = i0Var2.g(g1Var) | i0Var2.g(jVarB);
                            objU9 = i0Var2.U();
                            if (zG6) {
                                objU9 = new MenuComposeScreenKt$MenuComposeScreen$7$7$1(jVarB, g1Var, null);
                                i0Var2.t0(objU9);
                            } else {
                                objU9 = new MenuComposeScreenKt$MenuComposeScreen$7$7$1(jVarB, g1Var, null);
                                i0Var2.t0(objU9);
                            }
                            androidx.compose.runtime.j.g(i0Var2, numValueOf5, (Function2) objU9);
                            Boolean boolValueOf11 = Boolean.valueOf(((d8) y2Var4.getValue()).b);
                            Float fValueOf2 = Float.valueOf(f5);
                            zD = i0Var2.d(f5) | i0Var2.g(function9) | i0Var2.g(y2Var4);
                            objU10 = i0Var2.U();
                            if (zD) {
                                androidx.compose.runtime.y2 y2Var12 = y2Var4;
                                androidx.compose.runtime.q2 q2Var7 = q2Var2;
                                MenuComposeScreenKt$MenuComposeScreen$7$8$1 menuComposeScreenKt$MenuComposeScreen$7$8$2 = new MenuComposeScreenKt$MenuComposeScreen$7$8$1(f5, function9, q2Var7, y2Var12, null);
                                q2Var3 = q2Var7;
                                y2Var5 = y2Var12;
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$8$2);
                                objU10 = menuComposeScreenKt$MenuComposeScreen$7$8$2;
                            } else {
                                androidx.compose.runtime.y2 y2Var13 = y2Var4;
                                androidx.compose.runtime.q2 q2Var8 = q2Var2;
                                MenuComposeScreenKt$MenuComposeScreen$7$8$1 menuComposeScreenKt$MenuComposeScreen$7$8$3 = new MenuComposeScreenKt$MenuComposeScreen$7$8$1(f5, function9, q2Var8, y2Var13, null);
                                q2Var3 = q2Var8;
                                y2Var5 = y2Var13;
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$8$3);
                                objU10 = menuComposeScreenKt$MenuComposeScreen$7$8$3;
                            }
                            androidx.compose.runtime.j.i(boolValueOf11, fValueOf2, (Function2) objU10, i0Var2);
                            Boolean boolValueOf12 = Boolean.valueOf(((vf) y2VarCollectAsStateWithLifecycle.getValue()).f35810a);
                            zG7 = i0Var2.g(y2VarCollectAsStateWithLifecycle) | i0Var2.i(pbVar3);
                            objU11 = i0Var2.U();
                            if (zG7) {
                                objU11 = new MenuComposeScreenKt$MenuComposeScreen$7$9$1(pbVar3, y2VarCollectAsStateWithLifecycle, null);
                                i0Var2.t0(objU11);
                            } else {
                                objU11 = new MenuComposeScreenKt$MenuComposeScreen$7$9$1(pbVar3, y2VarCollectAsStateWithLifecycle, null);
                                i0Var2.t0(objU11);
                            }
                            androidx.compose.runtime.j.g(i0Var2, boolValueOf12, (Function2) objU11);
                            if (((d8) y2Var5.getValue()).b) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            zI3 = i0Var2.i(pbVar3);
                            objU12 = i0Var2.U();
                            if (zI3) {
                                i7 = 0;
                                objU12 = new la(pbVar3, 0);
                                i0Var2.t0(objU12);
                            } else {
                                i7 = 0;
                                objU12 = new la(pbVar3, 0);
                                i0Var2.t0(objU12);
                            }
                            coil3.svg.internal.a.a(z8, (Function0) objU12, i0Var2, i7, i7);
                            if (((wb) y2VarCollectAsStateWithLifecycle10.getValue()).b) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            zI4 = i0Var2.i(pbVar3);
                            objU13 = i0Var2.U();
                            if (zI4) {
                                objU13 = new la(pbVar3, 1);
                                i0Var2.t0(objU13);
                            } else {
                                objU13 = new la(pbVar3, 1);
                                i0Var2.t0(objU13);
                            }
                            coil3.svg.internal.a.a(z9, (Function0) objU13, i0Var2, 0, 0);
                            k0Var = androidx.compose.foundation.layout.n2.f3607c;
                            i0Var2.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
                            i0Var2.s(false);
                            androidx.compose.ui.q qVarD6 = androidx.compose.foundation.p.d(k0Var, wVar5.Q1(), androidx.compose.ui.graphics.i0.b);
                            objU14 = i0Var2.U();
                            if (objU14 == w0Var) {
                                objU14 = new t6(4, h1Var7);
                                i0Var2.t0(objU14);
                            }
                            androidx.compose.ui.q qVarH2 = androidx.compose.ui.layout.f0.h(qVarD6, (Function1) objU14);
                            function11 = function0;
                            zG8 = i0Var2.g(function11);
                            objU15 = i0Var2.U();
                            if (zG8) {
                                objU15 = new me(function11, 3);
                                i0Var2.t0(objU15);
                            } else {
                                objU15 = new me(function11, 3);
                                i0Var2.t0(objU15);
                            }
                            androidx.compose.ui.q qVarA4 = androidx.compose.ui.input.pointer.f0.a(qVarH2, function11, (PointerInputEventHandler) objU15);
                            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                            int iHashCode2 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var2, qVarA4);
                            androidx.compose.ui.node.g.N0.getClass();
                            function12 = androidx.compose.ui.node.f.b;
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function12);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD2, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var2, qVarD7, androidx.compose.ui.node.f.f7794d);
                            if (((d8) y2Var5.getValue()).f34805a) {
                                i0Var2.j0(776282841);
                                kotlinx.coroutines.flow.e0 e0Var2 = pbVar3.s2;
                                int i16 = ((d8) y2Var5.getValue()).f34806c;
                                zI6 = i0Var2.i(pbVar3);
                                objU23 = i0Var2.U();
                                if (zI6) {
                                    pbVar4 = pbVar3;
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$1$2 = new MenuComposeScreenKt$MenuComposeScreen$7$14$1$1(2, pbVar4, pb.class, "onBrandPageAssetReady", "onBrandPageAssetReady(ILjava/lang/Long;)V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$1$2);
                                    objU23 = menuComposeScreenKt$MenuComposeScreen$7$14$1$2;
                                } else {
                                    pbVar4 = pbVar3;
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$1$3 = new MenuComposeScreenKt$MenuComposeScreen$7$14$1$1(2, pbVar4, pb.class, "onBrandPageAssetReady", "onBrandPageAssetReady(ILjava/lang/Long;)V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$1$3);
                                    objU23 = menuComposeScreenKt$MenuComposeScreen$7$14$1$3;
                                }
                                Function2 function110 = (Function2) ((kotlin.reflect.f) objU23);
                                zI7 = i0Var2.i(pbVar4);
                                objU24 = i0Var2.U();
                                if (zI7) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$2$2 = new MenuComposeScreenKt$MenuComposeScreen$7$14$2$1(0, pbVar4, pb.class, "pauseBrandPages", "pauseBrandPages()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$2$2);
                                    objU24 = menuComposeScreenKt$MenuComposeScreen$7$14$2$2;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$2$3 = new MenuComposeScreenKt$MenuComposeScreen$7$14$2$1(0, pbVar4, pb.class, "pauseBrandPages", "pauseBrandPages()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$2$3);
                                    objU24 = menuComposeScreenKt$MenuComposeScreen$7$14$2$3;
                                }
                                Function0 function111 = (Function0) ((kotlin.reflect.f) objU24);
                                zI8 = i0Var2.i(pbVar4);
                                objU25 = i0Var2.U();
                                if (zI8) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$3$2 = new MenuComposeScreenKt$MenuComposeScreen$7$14$3$1(0, pbVar4, pb.class, "resumeBrandPages", "resumeBrandPages()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$3$2);
                                    objU25 = menuComposeScreenKt$MenuComposeScreen$7$14$3$2;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$3$3 = new MenuComposeScreenKt$MenuComposeScreen$7$14$3$1(0, pbVar4, pb.class, "resumeBrandPages", "resumeBrandPages()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$3$3);
                                    objU25 = menuComposeScreenKt$MenuComposeScreen$7$14$3$3;
                                }
                                Function0 function112 = (Function0) ((kotlin.reflect.f) objU25);
                                zI9 = i0Var2.i(pbVar4);
                                objU26 = i0Var2.U();
                                if (zI9) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$4$1 menuComposeScreenKt$MenuComposeScreen$7$14$4$2 = new MenuComposeScreenKt$MenuComposeScreen$7$14$4$1(0, pbVar4, pb.class, "showNextBrandPage", "showNextBrandPage()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$4$2);
                                    objU26 = menuComposeScreenKt$MenuComposeScreen$7$14$4$2;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$4$1 menuComposeScreenKt$MenuComposeScreen$7$14$4$3 = new MenuComposeScreenKt$MenuComposeScreen$7$14$4$1(0, pbVar4, pb.class, "showNextBrandPage", "showNextBrandPage()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$4$3);
                                    objU26 = menuComposeScreenKt$MenuComposeScreen$7$14$4$3;
                                }
                                Function0 function113 = (Function0) ((kotlin.reflect.f) objU26);
                                zI10 = i0Var2.i(pbVar4);
                                objU27 = i0Var2.U();
                                if (zI10) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$5$1 menuComposeScreenKt$MenuComposeScreen$7$14$5$2 = new MenuComposeScreenKt$MenuComposeScreen$7$14$5$1(0, pbVar4, pb.class, "showPreviousBrandPage", "showPreviousBrandPage()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$5$2);
                                    objU27 = menuComposeScreenKt$MenuComposeScreen$7$14$5$2;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$5$1 menuComposeScreenKt$MenuComposeScreen$7$14$5$3 = new MenuComposeScreenKt$MenuComposeScreen$7$14$5$1(0, pbVar4, pb.class, "showPreviousBrandPage", "showPreviousBrandPage()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$5$3);
                                    objU27 = menuComposeScreenKt$MenuComposeScreen$7$14$5$3;
                                }
                                Function0 function114 = (Function0) ((kotlin.reflect.f) objU27);
                                zI11 = i0Var2.i(pbVar4);
                                objU28 = i0Var2.U();
                                if (zI11) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$6$1 menuComposeScreenKt$MenuComposeScreen$7$14$6$2 = new MenuComposeScreenKt$MenuComposeScreen$7$14$6$1(0, pbVar4, pb.class, "onBackPressed", "onBackPressed()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$6$2);
                                    objU28 = menuComposeScreenKt$MenuComposeScreen$7$14$6$2;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$6$1 menuComposeScreenKt$MenuComposeScreen$7$14$6$3 = new MenuComposeScreenKt$MenuComposeScreen$7$14$6$1(0, pbVar4, pb.class, "onBackPressed", "onBackPressed()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$6$3);
                                    objU28 = menuComposeScreenKt$MenuComposeScreen$7$14$6$3;
                                }
                                Function0 function115 = (Function0) ((kotlin.reflect.f) objU28);
                                zI12 = i0Var2.i(pbVar4);
                                objU29 = i0Var2.U();
                                if (zI12) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$7$1 menuComposeScreenKt$MenuComposeScreen$7$14$7$2 = new MenuComposeScreenKt$MenuComposeScreen$7$14$7$1(1, pbVar4, pb.class, "onBrandPageSelected", "onBrandPageSelected(I)V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$7$2);
                                    objU29 = menuComposeScreenKt$MenuComposeScreen$7$14$7$2;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$7$1 menuComposeScreenKt$MenuComposeScreen$7$14$7$3 = new MenuComposeScreenKt$MenuComposeScreen$7$14$7$1(1, pbVar4, pb.class, "onBrandPageSelected", "onBrandPageSelected(I)V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$7$3);
                                    objU29 = menuComposeScreenKt$MenuComposeScreen$7$14$7$3;
                                }
                                l8.d(e0Var2, y2Var3, y2Var8, i16, function110, function111, function112, function113, function114, function115, (Function1) ((kotlin.reflect.f) objU29), k0Var, i0Var2, 384);
                                i0Var2 = i0Var2;
                            } else {
                                pbVar4 = pbVar3;
                                i0Var2.j0(746337895);
                            }
                            i0Var2.v();
                            androidx.compose.runtime.w1[] w1VarArr2 = {in.swiggy.android.widget.menu.header.compose.kit.b0.f75488a.c(y2Var9), in.swiggy.android.widget.menu.header.compose.kit.b.a().c(y2VarCollectAsStateWithLifecycle11), in.swiggy.android.widget.menu.filter.badge.compose.u.f75307a.c(in.swiggy.android.widget.menu.filter.badge.compose.u.b(i0Var2))};
                            final in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                            final Function1 function26 = function5;
                            final Function2 function27 = function2;
                            final androidx.compose.runtime.y2 y2Var14 = y2Var5;
                            pbVar5 = pbVar4;
                            final androidx.compose.runtime.q2 q2Var9 = q2Var3;
                            androidx.compose.runtime.j.b(w1VarArr2, androidx.compose.runtime.internal.g.d(1600354971, new Function2() { // from class: in.swiggy.android.compose.screen.host.ua
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    androidx.compose.ui.q qVarD8;
                                    boolean z18;
                                    androidx.compose.runtime.i0 i0Var7;
                                    androidx.compose.runtime.y2 y2Var15;
                                    boolean z19;
                                    boolean z20;
                                    boolean z21;
                                    boolean z22;
                                    boolean z23;
                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                                    int iIntValue3 = ((Integer) obj4).intValue();
                                    androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar3;
                                    if (i0Var8.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                        androidx.compose.foundation.layout.k0 k0Var2 = androidx.compose.foundation.layout.n2.f3607c;
                                        Object objU411 = i0Var8.U();
                                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                        if (objU411 == w0Var3) {
                                            objU411 = new na(q2Var9, 0);
                                            i0Var8.t0(objU411);
                                        }
                                        androidx.compose.ui.q qVarA5 = androidx.compose.ui.input.nestedscroll.d.a(androidx.compose.foundation.layout.n1.f(k0Var2, (Function1) objU411), dbVar3, null);
                                        androidx.compose.runtime.y2 y2Var16 = y2Var14;
                                        boolean z24 = ((d8) y2Var16.getValue()).f34805a;
                                        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                                        if (z24) {
                                            i0Var8.j0(2038307871);
                                            i0Var8.s(false);
                                            qVarD8 = nVar2;
                                        } else {
                                            i0Var8.j0(2038386766);
                                            i0Var8.j0(468356887);
                                            in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var8.k(in.swiggy.android.dls.compose.theme.i0.b);
                                            i0Var8.s(false);
                                            qVarD8 = androidx.compose.foundation.p.d(nVar2, wVar6.Q1(), androidx.compose.ui.graphics.i0.b);
                                            i0Var8.s(false);
                                        }
                                        androidx.compose.ui.q qVarThen = qVarA5.then(qVarD8);
                                        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                                        androidx.compose.foundation.layout.d dVar4 = androidx.compose.foundation.layout.k.f3587c;
                                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar4, eVar, i0Var8, 0);
                                        int iHashCode3 = Long.hashCode(i0Var8.T);
                                        androidx.compose.runtime.internal.k kVarM3 = i0Var8.m();
                                        androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var8, qVarThen);
                                        androidx.compose.ui.node.g.N0.getClass();
                                        Function0 function28 = androidx.compose.ui.node.f.b;
                                        i0Var8.n0();
                                        if (i0Var8.S) {
                                            i0Var8.l(function28);
                                        } else {
                                            i0Var8.w0();
                                        }
                                        Function2 function29 = androidx.compose.ui.node.f.f7797g;
                                        androidx.compose.runtime.j.r(i0Var8, a0VarA, function29);
                                        Function2 function210 = androidx.compose.ui.node.f.f7796f;
                                        androidx.compose.runtime.j.r(i0Var8, kVarM3, function210);
                                        Integer numValueOf6 = Integer.valueOf(iHashCode3);
                                        Function2 function211 = androidx.compose.ui.node.f.f7800j;
                                        androidx.compose.runtime.j.r(i0Var8, numValueOf6, function211);
                                        Function1 function212 = androidx.compose.ui.node.f.f7801k;
                                        androidx.compose.runtime.j.q(i0Var8, function212);
                                        Function2 function213 = androidx.compose.ui.node.f.f7794d;
                                        androidx.compose.runtime.j.r(i0Var8, qVarD9, function213);
                                        boolean z25 = z13;
                                        pb pbVar14 = pbVar5;
                                        in.swiggy.android.widget.list.paging.j jVar = jVarB;
                                        in.swiggy.android.widget.compose.factory.a aVar4 = aVar3;
                                        float f9 = f3;
                                        Function1 function214 = function26;
                                        androidx.compose.runtime.y2 y2Var17 = y2VarCollectAsStateWithLifecycle13;
                                        androidx.compose.runtime.y2 y2Var18 = y2VarCollectAsStateWithLifecycle4;
                                        androidx.compose.runtime.h1 h1Var10 = h1Var5;
                                        if (z25) {
                                            i0Var8.j0(1569410164);
                                            androidx.compose.runtime.i0 i0Var9 = i0Var8;
                                            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle14 = FlowExtKt.collectAsStateWithLifecycle(pbVar14.g2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var9, 0, 7);
                                            boolean z26 = z17;
                                            boolean z27 = zBooleanValue;
                                            androidx.compose.runtime.y2 y2Var19 = y2VarCollectAsStateWithLifecycle5;
                                            if (z26 || z27 || ((Boolean) y2Var17.getValue()).booleanValue() || ((Boolean) y2Var19.getValue()).booleanValue()) {
                                                y2Var15 = y2Var19;
                                                z19 = false;
                                                i0Var9.j0(1537447645);
                                            } else {
                                                i0Var9.j0(1569435460);
                                                Object objU412 = i0Var9.U();
                                                if (objU412 == w0Var3) {
                                                    objU412 = new y3(g1Var5, 2);
                                                    i0Var9.t0(objU412);
                                                }
                                                y2Var15 = y2Var19;
                                                ag.c(null, (Function1) objU412, androidx.compose.runtime.internal.g.d(1950325595, new h7(1, pbVar14, y2VarCollectAsStateWithLifecycle14), i0Var9), i0Var9, 432, 1);
                                                i0Var9 = i0Var9;
                                                z19 = false;
                                            }
                                            i0Var9.s(z19);
                                            androidx.compose.ui.q qVarA6 = androidx.compose.foundation.layout.b0.a(nVar2);
                                            androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z19);
                                            int iHashCode4 = Long.hashCode(i0Var9.T);
                                            androidx.compose.runtime.internal.k kVarM4 = i0Var9.m();
                                            androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var9, qVarA6);
                                            i0Var9.n0();
                                            if (i0Var9.S) {
                                                i0Var9.l(function28);
                                            } else {
                                                i0Var9.w0();
                                            }
                                            androidx.compose.runtime.j.r(i0Var9, z0VarD3, function29);
                                            androidx.compose.runtime.j.r(i0Var9, kVarM4, function210);
                                            androidx.activity.a.u(iHashCode4, i0Var9, function211, i0Var9, function212);
                                            androidx.compose.runtime.j.r(i0Var9, qVarD10, function213);
                                            androidx.compose.runtime.i0 i0Var10 = i0Var9;
                                            mb.e(r10, (kotlinx.collections.immutable.b) y2Var18.getValue(), jVar, ((Boolean) y2Var17.getValue()).booleanValue() || ((Boolean) ((androidx.compose.runtime.w2) h1Var10).getValue()).booleanValue(), aVar4, k0Var2, false, ((d8) y2Var16.getValue()).f34805a, !((d8) y2Var16.getValue()).f34805a, !((d8) y2Var16.getValue()).f34805a, f9, i12, function13, function214, i0Var10, 229376, 384, 64);
                                            i0Var7 = i0Var10;
                                            if (z27 || ((Boolean) y2Var17.getValue()).booleanValue()) {
                                                z20 = false;
                                                z21 = true;
                                                i0Var7.j0(-1536043042);
                                            } else {
                                                i0Var7.j0(-1501970694);
                                                Function2 function215 = function27;
                                                boolean zG13 = i0Var7.g(function215);
                                                Object objU52 = i0Var7.U();
                                                if (zG13 || objU52 == w0Var3) {
                                                    objU52 = new ka(2, function215);
                                                    i0Var7.t0(objU52);
                                                }
                                                androidx.compose.ui.q qVarThen2 = androidx.compose.foundation.layout.w.f3660a.a(nVar2, androidx.compose.ui.b.b).then(in.swiggy.android.widget.compose.kit.e.g(true, (Function1) objU52, i0Var7, 6));
                                                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar4, eVar, i0Var7, 0);
                                                int iHashCode5 = Long.hashCode(i0Var7.T);
                                                androidx.compose.runtime.internal.k kVarM5 = i0Var7.m();
                                                androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var7, qVarThen2);
                                                i0Var7.n0();
                                                if (i0Var7.S) {
                                                    i0Var7.l(function28);
                                                } else {
                                                    i0Var7.w0();
                                                }
                                                androidx.compose.runtime.j.r(i0Var7, a0VarA2, function29);
                                                androidx.compose.runtime.j.r(i0Var7, kVarM5, function210);
                                                androidx.activity.a.u(iHashCode5, i0Var7, function211, i0Var7, function212);
                                                androidx.compose.runtime.j.r(i0Var7, qVarD11, function213);
                                                boolean zBooleanValue2 = ((Boolean) y2Var15.getValue()).booleanValue();
                                                androidx.compose.runtime.h1 h1Var11 = h1Var3;
                                                if (zBooleanValue2 && ((xf) h1Var11.getValue()).f35914a) {
                                                    i0Var7.j0(-717037648);
                                                    ag.c(null, null, androidx.compose.runtime.internal.g.d(210980836, new oa(pbVar14, y2VarCollectAsStateWithLifecycle14, y2VarCollectAsStateWithLifecycle9, h1Var11), i0Var7), i0Var7, 384, 3);
                                                    i0Var7 = i0Var7;
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                    i0Var7.j0(-751919313);
                                                }
                                                i0Var7.s(z22);
                                                boolean z28 = ((xf) h1Var11.getValue()).f35916d;
                                                in.swiggy.android.widget.compose.kit.h0 h0Var2 = h0Var;
                                                if (!z28 || h0Var2 == null) {
                                                    if (((xf) h1Var11.getValue()).f35917e != null || (((xf) h1Var11.getValue()).f35916d && h0Var2 != null)) {
                                                        z23 = false;
                                                        i0Var7.j0(-751919313);
                                                    } else {
                                                        i0Var7.j0(-714491587);
                                                        z23 = false;
                                                        kc.h(i0Var7, 0);
                                                    }
                                                    i0Var7.s(z23);
                                                } else {
                                                    i0Var7.j0(-715203688);
                                                    boolean z29 = ((xf) h1Var11.getValue()).f35917e == null;
                                                    Object objU53 = i0Var7.U();
                                                    if (objU53 == w0Var3) {
                                                        objU53 = new y3(g1Var3, 3);
                                                        i0Var7.t0(objU53);
                                                    }
                                                    ag.b(h0Var2, aVar4, z29, (Function1) objU53, i0Var7, 3136);
                                                    i0Var7.s(false);
                                                }
                                                String str2 = ((xf) h1Var11.getValue()).f35917e;
                                                androidx.compose.runtime.y2 y2Var110 = y2VarCollectAsStateWithLifecycle;
                                                if (str2 == null || ((vf) y2Var110.getValue()).f35810a) {
                                                    str2 = null;
                                                }
                                                Object objU54 = i0Var7.U();
                                                if (objU54 == w0Var3) {
                                                    objU54 = new y3(g1Var2, 4);
                                                    i0Var7.t0(objU54);
                                                }
                                                kc.a(str2, (Function1) objU54, null, i0Var7, 48);
                                                if (((Boolean) y2Var15.getValue()).booleanValue() && !((vf) y2Var110.getValue()).f35810a && ((xf) h1Var11.getValue()).f35915c) {
                                                    i0Var7.j0(-713301497);
                                                    z20 = false;
                                                    ag.d(i0Var7, 0);
                                                } else {
                                                    z20 = false;
                                                    i0Var7.j0(-751919313);
                                                }
                                                i0Var7.s(z20);
                                                z21 = true;
                                                i0Var7.s(true);
                                            }
                                            i0Var7.s(z20);
                                            i0Var7.s(z21);
                                            i0Var7.s(z20);
                                            z18 = true;
                                        } else {
                                            i0Var8.j0(1576333239);
                                            z18 = true;
                                            mb.e(pbVar14, (kotlinx.collections.immutable.b) y2Var18.getValue(), jVar, ((Boolean) y2Var17.getValue()).booleanValue() || ((Boolean) ((androidx.compose.runtime.w2) h1Var10).getValue()).booleanValue(), aVar4, androidx.compose.foundation.layout.b0.a(nVar2), false, ((d8) y2Var16.getValue()).f34805a, !((d8) y2Var16.getValue()).f34805a, !((d8) y2Var16.getValue()).f34805a, f9, 0, null, function214, i0Var8, MessageValidator.MAX_MESSAGE_LEN, 0, 6208);
                                            i0Var7 = i0Var8;
                                            i0Var7.s(false);
                                        }
                                        i0Var7.s(z18);
                                    } else {
                                        i0Var8.c0();
                                    }
                                    return Unit.f87273a;
                                }
                            }, i0Var2), i0Var2, 56);
                            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6885h;
                            androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.f3660a;
                            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                            androidx.compose.ui.q qVarG2 = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(wVar6.a(nVar2, gVar2), 1.0f), fN1);
                            int i17 = androidx.compose.ui.graphics.a0.f7016l;
                            androidx.compose.ui.q qVarD8 = androidx.compose.foundation.p.d(qVarG2, com.google.android.material.shape.e.w(), androidx.compose.ui.graphics.i0.b);
                            objU16 = i0Var2.U();
                            if (objU16 == w0Var) {
                                objU16 = new a8(19);
                                i0Var2.t0(objU16);
                            }
                            androidx.compose.foundation.layout.r.a(androidx.compose.ui.layout.f0.h(qVarD8, (Function1) objU16), i0Var2, 0);
                            boolean zB2 = mb.b(y2VarCollectAsStateWithLifecycle).b();
                            androidx.compose.ui.q qVarD9 = androidx.compose.foundation.layout.n2.d(nVar2);
                            Unit unit2 = Unit.f87273a;
                            objU17 = i0Var2.U();
                            if (objU17 == w0Var) {
                                objU17 = cb.f34749a;
                                i0Var2.t0(objU17);
                            }
                            androidx.compose.ui.q qVarA5 = androidx.compose.ui.input.pointer.f0.a(qVarD9, unit2, (PointerInputEventHandler) objU17);
                            androidx.compose.animation.core.w1 w1VarI5 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, s0.f35545f, 2);
                            objU18 = i0Var2.U();
                            if (objU18 == w0Var) {
                                objU18 = new a8(20);
                                i0Var2.t0(objU18);
                            }
                            androidx.compose.animation.f0 f0VarP3 = androidx.compose.animation.c0.p(w1VarI5, (Function1) objU18);
                            androidx.compose.animation.core.w1 w1VarI6 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, s0.f35546g, 2);
                            objU19 = i0Var2.U();
                            if (objU19 == w0Var) {
                                objU19 = new a8(20);
                                i0Var2.t0(objU19);
                            }
                            androidx.compose.runtime.i0 i0Var7 = i0Var2;
                            androidx.compose.animation.o.d(zB2, qVarA5, f0VarP3, androidx.compose.animation.c0.s(w1VarI6, (Function1) objU19), null, androidx.compose.runtime.internal.g.d(-1169567869, new za(pbVar5, aVar3, y2VarCollectAsStateWithLifecycle, y2VarCollectAsStateWithLifecycle2, y2VarCollectAsStateWithLifecycle3), i0Var2), i0Var7, 200064, 16);
                            i0Var3 = i0Var7;
                            if (mb.b(y2VarCollectAsStateWithLifecycle).b()) {
                                pbVar6 = pbVar5;
                                i0Var3.j0(746337895);
                            } else {
                                pbVar6 = pbVar5;
                                i0Var3.j0(746337895);
                            }
                            i0Var3.v();
                            str = (String) y2VarCollectAsStateWithLifecycle8.getValue();
                            if (str != null) {
                                str = null;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                i0Var3.j0(790093557);
                                i0Var3.v();
                                pbVar7 = pbVar6;
                                i8 = 6;
                                wVar = null;
                            } else {
                                i0Var3.j0(790093558);
                                zI5 = i0Var3.i(pbVar6);
                                objU20 = i0Var3.U();
                                if (zI5) {
                                    pbVar7 = pbVar6;
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$19$1$2 = new MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1(0, pbVar7, pb.class, "onEoUnlockAnimationFinished", "onEoUnlockAnimationFinished()V", 0);
                                    i0Var3.t0(menuComposeScreenKt$MenuComposeScreen$7$14$19$1$2);
                                    objU20 = menuComposeScreenKt$MenuComposeScreen$7$14$19$1$2;
                                } else {
                                    pbVar7 = pbVar6;
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$19$1$3 = new MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1(0, pbVar7, pb.class, "onEoUnlockAnimationFinished", "onEoUnlockAnimationFinished()V", 0);
                                    i0Var3.t0(menuComposeScreenKt$MenuComposeScreen$7$14$19$1$3);
                                    objU20 = menuComposeScreenKt$MenuComposeScreen$7$14$19$1$3;
                                }
                                i8 = 6;
                                wVar = null;
                                s0.j(str, (Function0) ((kotlin.reflect.f) objU20), null, i0Var3, 6);
                                i0Var3.v();
                            }
                            androidx.compose.ui.q qVarA6 = wVar6.a(nVar2, gVar2);
                            androidx.compose.animation.core.w1 w1VarI7 = androidx.compose.animation.core.c.i(220, 0, wVar, i8);
                            objU21 = i0Var3.U();
                            if (objU21 == w0Var) {
                                i9 = 20;
                                objU21 = new a8(20);
                                i0Var3.t0(objU21);
                            } else {
                                i9 = 20;
                            }
                            androidx.compose.animation.f0 f0VarP4 = androidx.compose.animation.c0.p(w1VarI7, (Function1) objU21);
                            androidx.compose.animation.core.w1 w1VarI8 = androidx.compose.animation.core.c.i(240, 0, wVar, i8);
                            objU22 = i0Var3.U();
                            if (objU22 == w0Var) {
                                objU22 = new a8(i9);
                                i0Var3.t0(objU22);
                            }
                            androidx.compose.animation.g0 g0VarS2 = androidx.compose.animation.c0.s(w1VarI8, (Function1) objU22);
                            final Function1 function28 = function3;
                            androidx.compose.runtime.internal.f fVarD2 = androidx.compose.runtime.internal.g.d(2063082988, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.screen.host.bb
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                    ((Integer) obj5).getClass();
                                    ((androidx.compose.animation.p) obj3).getClass();
                                    androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj4);
                                    Function2 function29 = function27;
                                    boolean zG13 = i0Var8.g(function29);
                                    Object objU52 = i0Var8.U();
                                    androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                    if (zG13 || objU52 == w0Var3) {
                                        objU52 = new ka(1, function29);
                                        i0Var8.t0(objU52);
                                    }
                                    androidx.compose.ui.q qVarG3 = in.swiggy.android.widget.compose.kit.e.g(true, (Function1) objU52, i0Var8, 6);
                                    k9 k9Var2 = (k9) y2VarCollectAsStateWithLifecycle7.getValue();
                                    pb pbVar14 = pbVar7;
                                    boolean zI16 = i0Var8.i(pbVar14);
                                    Object objU53 = i0Var8.U();
                                    if (zI16 || objU53 == w0Var3) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$22$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$1$1(0, pbVar14, pb.class, "onCartFooterClick", "onCartFooterClick()V", 0);
                                        i0Var8.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1);
                                        objU53 = menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1;
                                    }
                                    Function0 function210 = (Function0) ((kotlin.reflect.f) objU53);
                                    boolean zI17 = i0Var8.i(pbVar14);
                                    Object objU54 = i0Var8.U();
                                    if (zI17 || objU54 == w0Var3) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$22$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$2$1(0, pbVar14, pb.class, "onViewAllCartsClick", "onViewAllCartsClick()V", 0);
                                        i0Var8.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1);
                                        objU54 = menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1;
                                    }
                                    Function0 function211 = (Function0) ((kotlin.reflect.f) objU54);
                                    boolean zI18 = i0Var8.i(pbVar14);
                                    Object objU55 = i0Var8.U();
                                    if (zI18 || objU55 == w0Var3) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$22$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$3$1(0, pbVar14, pb.class, "onCartFooterShown", "onCartFooterShown()V", 0);
                                        i0Var8.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1);
                                        objU55 = menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1;
                                    }
                                    Function0 function212 = (Function0) ((kotlin.reflect.f) objU55);
                                    boolean z18 = ((d8) y2Var14.getValue()).f34805a;
                                    Object objU56 = i0Var8.U();
                                    if (objU56 == w0Var3) {
                                        objU56 = new y3(g1Var6, 1);
                                        i0Var8.t0(objU56);
                                    }
                                    e9.b(k9Var2, function210, function211, function212, function28, z18, androidx.compose.ui.layout.f0.h(androidx.compose.ui.n.b, (Function1) objU56).then(qVarG3), i0Var8, 0);
                                    return Unit.f87273a;
                                }
                            }, i0Var3);
                            androidx.compose.runtime.i0 i0Var8 = i0Var3;
                            androidx.compose.animation.o.d(z5, qVarA6, f0VarP4, g0VarS2, null, fVarD2, i0Var8, 200064, 16);
                            i0Var8.u();
                        }
                        z3 = false;
                        z4 = ((k9) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof j9;
                        Boolean boolValueOf13 = Boolean.valueOf(z4);
                        Boolean boolValueOf14 = Boolean.valueOf(z3);
                        boolean zH4 = i0Var4.h(z4) | i0Var4.h(z3);
                        function6 = function4;
                        zG = zH4 | i0Var4.g(function6);
                        objU = i0Var4.U();
                        if (zG) {
                            objU = new MenuComposeScreenKt$MenuComposeScreen$7$1$1(z4, z3, function6, null);
                            i0Var4.t0(objU);
                        } else {
                            objU = new MenuComposeScreenKt$MenuComposeScreen$7$1$1(z4, z3, function6, null);
                            i0Var4.t0(objU);
                        }
                        androidx.compose.runtime.j.i(boolValueOf13, boolValueOf14, (Function2) objU, i0Var4);
                        if (z3) {
                            i10 = ((androidx.compose.runtime.s2) g1Var6).i();
                            numValueOf = Integer.valueOf(i10);
                            if (i10 <= 0) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                fN0 = dVar2.n0(numValueOf.intValue());
                            } else {
                                androidx.compose.animation.core.x xVar3 = e9.f34866a;
                                fN0 = 84.0f;
                            }
                        } else {
                            fN0 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        i0Var4.j0(1546370905);
                        WeakHashMap weakHashMap2 = androidx.compose.foundation.layout.y2.v;
                        fN1 = dVar2.n0(com.moengage.core.internal.utils.a.q(i0Var4).f3696e.e().f9753d);
                        i0Var4.s(false);
                        String strD2 = androidx.compose.ui.unit.g.d(fN1);
                        int i18 = com.moengage.core.internal.utils.a.q(i0Var4).f3696e.e().f9753d;
                        i0Var4.j0(468356887);
                        androidx.compose.runtime.z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
                        in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(z2Var2);
                        i0Var4.s(false);
                        String strJ2 = androidx.compose.ui.graphics.a0.j(wVar7.Q1());
                        f3 = fN0;
                        z5 = z3;
                        StringBuilder sbR2 = androidx.activity.a.r(i18, "screen navInsetDp=", strD2, " rootInsetBottomPx=", " backgroundPrimary=");
                        sbR2.append(strJ2);
                        LogInstrumentation.d("MenuNavBarDebug", sbR2.toString());
                        if (z5) {
                            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            f4 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(((f3 - fN1) + 1.0f) - 5.0f))).f8729a;
                        }
                        if (((k9) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof g9) {
                            iVarI = androidx.compose.animation.core.c.g();
                        } else {
                            if (z5) {
                                i5 = 220;
                            } else {
                                i5 = 240;
                            }
                            iVarI = androidx.compose.animation.core.c.i(i5, 0, xVar, 2);
                        }
                        f5 = f2;
                        y2Var3 = y2Var2;
                        z6 = z14;
                        androidx.compose.runtime.y2 y2VarA3 = androidx.compose.animation.core.e.a(f4, iVarI, "menuFabCartOffset", i0Var4, 384, 8);
                        if (z5) {
                            f6 = 5.0f;
                        } else {
                            f6 = 16.0f;
                        }
                        if (((k9) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof g9) {
                            iVarI2 = androidx.compose.animation.core.c.g();
                        } else {
                            if (z5) {
                                i6 = 220;
                            } else {
                                i6 = 240;
                            }
                            iVarI2 = androidx.compose.animation.core.c.i(i6, 0, xVar, 2);
                        }
                        androidx.compose.runtime.y2 y2VarA4 = androidx.compose.animation.core.e.a(f6, iVarI2, "menuFabBottomPadding", i0Var4, 384, 8);
                        z7 = z2;
                        final boolean z18 = z15;
                        kc.g(map, map2, jVarB.b, (kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle4.getValue(), z7, z18, mb.c(y2VarCollectAsStateWithLifecycle13), i0Var4, 0);
                        i0Var2 = i0Var4;
                        zI = i0Var2.i(pbVar9) | i0Var2.g(h1VarW4) | i0Var2.g(h1VarW2) | i0Var2.g(h1VarW3) | i0Var2.g(jVarB) | i0Var2.g(h1VarW) | i0Var2.g(dVar2);
                        objU2 = i0Var2.U();
                        if (zI) {
                            w0Var = w0Var2;
                            if (objU2 == w0Var) {
                                pbVar2 = pbVar9;
                                h1Var2 = h1VarW;
                                dVar = dVar2;
                            }
                            androidx.compose.runtime.j.g(i0Var2, pbVar2, (Function2) objU2);
                            zI2 = i0Var2.i(d0Var);
                            objU3 = i0Var2.U();
                            if (zI2) {
                                q2Var = q2Var4;
                                objU3 = new ja(d0Var, h1Var8, q2Var);
                                i0Var2.t0(objU3);
                            } else {
                                q2Var = q2Var4;
                                objU3 = new ja(d0Var, h1Var8, q2Var);
                                i0Var2.t0(objU3);
                            }
                            function7 = (Function2) objU3;
                            zG2 = i0Var2.g(function7);
                            objU4 = i0Var2.U();
                            if (zG2) {
                                objU4 = new ka(0, function7);
                                i0Var2.t0(objU4);
                            } else {
                                objU4 = new ka(0, function7);
                                i0Var2.t0(objU4);
                            }
                            function8 = (Function1) objU4;
                            zH = i0Var2.h(((d8) y2Var7.getValue()).f34805a) | i0Var2.h(((d8) y2Var7.getValue()).b) | i0Var2.d(f5) | i0Var2.g(jVarB.b);
                            Object objU411 = i0Var2.U();
                            if (zH) {
                                q2Var2 = q2Var;
                                pb pbVar14 = pbVar2;
                                y2Var4 = y2Var7;
                                dbVar = new db(f5, y2Var4, q2Var2, h1Var8, function8, function7, pbVar14, jVarB);
                                function9 = function8;
                                pbVar3 = pbVar14;
                                i0Var2.t0(dbVar);
                            } else {
                                q2Var2 = q2Var;
                                pb pbVar15 = pbVar2;
                                y2Var4 = y2Var7;
                                dbVar = new db(f5, y2Var4, q2Var2, h1Var8, function8, function7, pbVar15, jVarB);
                                function9 = function8;
                                pbVar3 = pbVar15;
                                i0Var2.t0(dbVar);
                            }
                            final db dbVar4 = (db) dbVar;
                            Boolean bool4 = (Boolean) y2VarCollectAsStateWithLifecycle5.getValue();
                            bool4.getClass();
                            zG3 = i0Var2.g(y2VarCollectAsStateWithLifecycle5);
                            objU5 = i0Var2.U();
                            if (zG3) {
                                h1Var3 = h1Var;
                                objU5 = new MenuComposeScreenKt$MenuComposeScreen$7$3$1(h1Var3, y2VarCollectAsStateWithLifecycle5, null);
                                i0Var2.t0(objU5);
                            } else {
                                h1Var3 = h1Var;
                                objU5 = new MenuComposeScreenKt$MenuComposeScreen$7$3$1(h1Var3, y2VarCollectAsStateWithLifecycle5, null);
                                i0Var2.t0(objU5);
                            }
                            androidx.compose.runtime.j.g(i0Var2, bool4, (Function2) objU5);
                            Boolean boolValueOf15 = Boolean.valueOf(z6);
                            function10 = function1;
                            zG4 = i0Var2.g(function10) | i0Var2.h(z6);
                            objU6 = i0Var2.U();
                            if (zG4) {
                                objU6 = new MenuComposeScreenKt$MenuComposeScreen$7$4$1(function10, z6, null);
                                i0Var2.t0(objU6);
                            } else {
                                objU6 = new MenuComposeScreenKt$MenuComposeScreen$7$4$1(function10, z6, null);
                                i0Var2.t0(objU6);
                            }
                            androidx.compose.runtime.j.i(boolValueOf15, function10, (Function2) objU6, i0Var2);
                            Boolean boolValueOf16 = Boolean.valueOf(((pc) y2VarCollectAsStateWithLifecycle9.getValue()).f35383c);
                            zG5 = i0Var2.g(y2VarCollectAsStateWithLifecycle9) | i0Var2.g(jVarB);
                            objU7 = i0Var2.U();
                            if (zG5) {
                                objU7 = new MenuComposeScreenKt$MenuComposeScreen$7$5$1(jVarB, y2VarCollectAsStateWithLifecycle9, null);
                                i0Var2.t0(objU7);
                            } else {
                                objU7 = new MenuComposeScreenKt$MenuComposeScreen$7$5$1(jVarB, y2VarCollectAsStateWithLifecycle9, null);
                                i0Var2.t0(objU7);
                            }
                            androidx.compose.runtime.j.g(i0Var2, boolValueOf16, (Function2) objU7);
                            Boolean boolValueOf17 = Boolean.valueOf(z7);
                            zH2 = i0Var2.h(z7) | i0Var2.g(jVarB);
                            objU8 = i0Var2.U();
                            if (zH2) {
                                objU8 = new MenuComposeScreenKt$MenuComposeScreen$7$6$1(z7, jVarB, null);
                                i0Var2.t0(objU8);
                            } else {
                                objU8 = new MenuComposeScreenKt$MenuComposeScreen$7$6$1(z7, jVarB, null);
                                i0Var2.t0(objU8);
                            }
                            androidx.compose.runtime.j.g(i0Var2, boolValueOf17, (Function2) objU8);
                            g1Var = pbVar3.V;
                            Integer numValueOf6 = Integer.valueOf(((androidx.compose.runtime.s2) g1Var).i());
                            zG6 = i0Var2.g(g1Var) | i0Var2.g(jVarB);
                            objU9 = i0Var2.U();
                            if (zG6) {
                                objU9 = new MenuComposeScreenKt$MenuComposeScreen$7$7$1(jVarB, g1Var, null);
                                i0Var2.t0(objU9);
                            } else {
                                objU9 = new MenuComposeScreenKt$MenuComposeScreen$7$7$1(jVarB, g1Var, null);
                                i0Var2.t0(objU9);
                            }
                            androidx.compose.runtime.j.g(i0Var2, numValueOf6, (Function2) objU9);
                            Boolean boolValueOf18 = Boolean.valueOf(((d8) y2Var4.getValue()).b);
                            Float fValueOf3 = Float.valueOf(f5);
                            zD = i0Var2.d(f5) | i0Var2.g(function9) | i0Var2.g(y2Var4);
                            objU10 = i0Var2.U();
                            if (zD) {
                                androidx.compose.runtime.y2 y2Var15 = y2Var4;
                                androidx.compose.runtime.q2 q2Var10 = q2Var2;
                                MenuComposeScreenKt$MenuComposeScreen$7$8$1 menuComposeScreenKt$MenuComposeScreen$7$8$4 = new MenuComposeScreenKt$MenuComposeScreen$7$8$1(f5, function9, q2Var10, y2Var15, null);
                                q2Var3 = q2Var10;
                                y2Var5 = y2Var15;
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$8$4);
                                objU10 = menuComposeScreenKt$MenuComposeScreen$7$8$4;
                            } else {
                                androidx.compose.runtime.y2 y2Var16 = y2Var4;
                                androidx.compose.runtime.q2 q2Var11 = q2Var2;
                                MenuComposeScreenKt$MenuComposeScreen$7$8$1 menuComposeScreenKt$MenuComposeScreen$7$8$5 = new MenuComposeScreenKt$MenuComposeScreen$7$8$1(f5, function9, q2Var11, y2Var16, null);
                                q2Var3 = q2Var11;
                                y2Var5 = y2Var16;
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$8$5);
                                objU10 = menuComposeScreenKt$MenuComposeScreen$7$8$5;
                            }
                            androidx.compose.runtime.j.i(boolValueOf18, fValueOf3, (Function2) objU10, i0Var2);
                            Boolean boolValueOf19 = Boolean.valueOf(((vf) y2VarCollectAsStateWithLifecycle.getValue()).f35810a);
                            zG7 = i0Var2.g(y2VarCollectAsStateWithLifecycle) | i0Var2.i(pbVar3);
                            objU11 = i0Var2.U();
                            if (zG7) {
                                objU11 = new MenuComposeScreenKt$MenuComposeScreen$7$9$1(pbVar3, y2VarCollectAsStateWithLifecycle, null);
                                i0Var2.t0(objU11);
                            } else {
                                objU11 = new MenuComposeScreenKt$MenuComposeScreen$7$9$1(pbVar3, y2VarCollectAsStateWithLifecycle, null);
                                i0Var2.t0(objU11);
                            }
                            androidx.compose.runtime.j.g(i0Var2, boolValueOf19, (Function2) objU11);
                            if (((d8) y2Var5.getValue()).b) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            zI3 = i0Var2.i(pbVar3);
                            objU12 = i0Var2.U();
                            if (zI3) {
                                i7 = 0;
                                objU12 = new la(pbVar3, 0);
                                i0Var2.t0(objU12);
                            } else {
                                i7 = 0;
                                objU12 = new la(pbVar3, 0);
                                i0Var2.t0(objU12);
                            }
                            coil3.svg.internal.a.a(z8, (Function0) objU12, i0Var2, i7, i7);
                            if (((wb) y2VarCollectAsStateWithLifecycle10.getValue()).b) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            zI4 = i0Var2.i(pbVar3);
                            objU13 = i0Var2.U();
                            if (zI4) {
                                objU13 = new la(pbVar3, 1);
                                i0Var2.t0(objU13);
                            } else {
                                objU13 = new la(pbVar3, 1);
                                i0Var2.t0(objU13);
                            }
                            coil3.svg.internal.a.a(z9, (Function0) objU13, i0Var2, 0, 0);
                            k0Var = androidx.compose.foundation.layout.n2.f3607c;
                            i0Var2.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var2);
                            i0Var2.s(false);
                            androidx.compose.ui.q qVarD10 = androidx.compose.foundation.p.d(k0Var, wVar8.Q1(), androidx.compose.ui.graphics.i0.b);
                            objU14 = i0Var2.U();
                            if (objU14 == w0Var) {
                                objU14 = new t6(4, h1Var7);
                                i0Var2.t0(objU14);
                            }
                            androidx.compose.ui.q qVarH3 = androidx.compose.ui.layout.f0.h(qVarD10, (Function1) objU14);
                            function11 = function0;
                            zG8 = i0Var2.g(function11);
                            objU15 = i0Var2.U();
                            if (zG8) {
                                objU15 = new me(function11, 3);
                                i0Var2.t0(objU15);
                            } else {
                                objU15 = new me(function11, 3);
                                i0Var2.t0(objU15);
                            }
                            androidx.compose.ui.q qVarA7 = androidx.compose.ui.input.pointer.f0.a(qVarH3, function11, (PointerInputEventHandler) objU15);
                            androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                            int iHashCode3 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                            androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var2, qVarA7);
                            androidx.compose.ui.node.g.N0.getClass();
                            function12 = androidx.compose.ui.node.f.b;
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function12);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD3, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var2, kVarM3, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var2, qVarD11, androidx.compose.ui.node.f.f7794d);
                            if (((d8) y2Var5.getValue()).f34805a) {
                                i0Var2.j0(776282841);
                                kotlinx.coroutines.flow.e0 e0Var3 = pbVar3.s2;
                                int i19 = ((d8) y2Var5.getValue()).f34806c;
                                zI6 = i0Var2.i(pbVar3);
                                objU23 = i0Var2.U();
                                if (zI6) {
                                    pbVar4 = pbVar3;
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$1$4 = new MenuComposeScreenKt$MenuComposeScreen$7$14$1$1(2, pbVar4, pb.class, "onBrandPageAssetReady", "onBrandPageAssetReady(ILjava/lang/Long;)V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$1$4);
                                    objU23 = menuComposeScreenKt$MenuComposeScreen$7$14$1$4;
                                } else {
                                    pbVar4 = pbVar3;
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$1$5 = new MenuComposeScreenKt$MenuComposeScreen$7$14$1$1(2, pbVar4, pb.class, "onBrandPageAssetReady", "onBrandPageAssetReady(ILjava/lang/Long;)V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$1$5);
                                    objU23 = menuComposeScreenKt$MenuComposeScreen$7$14$1$5;
                                }
                                Function2 function116 = (Function2) ((kotlin.reflect.f) objU23);
                                zI7 = i0Var2.i(pbVar4);
                                objU24 = i0Var2.U();
                                if (zI7) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$2$4 = new MenuComposeScreenKt$MenuComposeScreen$7$14$2$1(0, pbVar4, pb.class, "pauseBrandPages", "pauseBrandPages()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$2$4);
                                    objU24 = menuComposeScreenKt$MenuComposeScreen$7$14$2$4;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$2$5 = new MenuComposeScreenKt$MenuComposeScreen$7$14$2$1(0, pbVar4, pb.class, "pauseBrandPages", "pauseBrandPages()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$2$5);
                                    objU24 = menuComposeScreenKt$MenuComposeScreen$7$14$2$5;
                                }
                                Function0 function117 = (Function0) ((kotlin.reflect.f) objU24);
                                zI8 = i0Var2.i(pbVar4);
                                objU25 = i0Var2.U();
                                if (zI8) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$3$4 = new MenuComposeScreenKt$MenuComposeScreen$7$14$3$1(0, pbVar4, pb.class, "resumeBrandPages", "resumeBrandPages()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$3$4);
                                    objU25 = menuComposeScreenKt$MenuComposeScreen$7$14$3$4;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$3$5 = new MenuComposeScreenKt$MenuComposeScreen$7$14$3$1(0, pbVar4, pb.class, "resumeBrandPages", "resumeBrandPages()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$3$5);
                                    objU25 = menuComposeScreenKt$MenuComposeScreen$7$14$3$5;
                                }
                                Function0 function118 = (Function0) ((kotlin.reflect.f) objU25);
                                zI9 = i0Var2.i(pbVar4);
                                objU26 = i0Var2.U();
                                if (zI9) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$4$1 menuComposeScreenKt$MenuComposeScreen$7$14$4$4 = new MenuComposeScreenKt$MenuComposeScreen$7$14$4$1(0, pbVar4, pb.class, "showNextBrandPage", "showNextBrandPage()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$4$4);
                                    objU26 = menuComposeScreenKt$MenuComposeScreen$7$14$4$4;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$4$1 menuComposeScreenKt$MenuComposeScreen$7$14$4$5 = new MenuComposeScreenKt$MenuComposeScreen$7$14$4$1(0, pbVar4, pb.class, "showNextBrandPage", "showNextBrandPage()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$4$5);
                                    objU26 = menuComposeScreenKt$MenuComposeScreen$7$14$4$5;
                                }
                                Function0 function119 = (Function0) ((kotlin.reflect.f) objU26);
                                zI10 = i0Var2.i(pbVar4);
                                objU27 = i0Var2.U();
                                if (zI10) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$5$1 menuComposeScreenKt$MenuComposeScreen$7$14$5$4 = new MenuComposeScreenKt$MenuComposeScreen$7$14$5$1(0, pbVar4, pb.class, "showPreviousBrandPage", "showPreviousBrandPage()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$5$4);
                                    objU27 = menuComposeScreenKt$MenuComposeScreen$7$14$5$4;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$5$1 menuComposeScreenKt$MenuComposeScreen$7$14$5$5 = new MenuComposeScreenKt$MenuComposeScreen$7$14$5$1(0, pbVar4, pb.class, "showPreviousBrandPage", "showPreviousBrandPage()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$5$5);
                                    objU27 = menuComposeScreenKt$MenuComposeScreen$7$14$5$5;
                                }
                                Function0 function1110 = (Function0) ((kotlin.reflect.f) objU27);
                                zI11 = i0Var2.i(pbVar4);
                                objU28 = i0Var2.U();
                                if (zI11) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$6$1 menuComposeScreenKt$MenuComposeScreen$7$14$6$4 = new MenuComposeScreenKt$MenuComposeScreen$7$14$6$1(0, pbVar4, pb.class, "onBackPressed", "onBackPressed()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$6$4);
                                    objU28 = menuComposeScreenKt$MenuComposeScreen$7$14$6$4;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$6$1 menuComposeScreenKt$MenuComposeScreen$7$14$6$5 = new MenuComposeScreenKt$MenuComposeScreen$7$14$6$1(0, pbVar4, pb.class, "onBackPressed", "onBackPressed()V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$6$5);
                                    objU28 = menuComposeScreenKt$MenuComposeScreen$7$14$6$5;
                                }
                                Function0 function1111 = (Function0) ((kotlin.reflect.f) objU28);
                                zI12 = i0Var2.i(pbVar4);
                                objU29 = i0Var2.U();
                                if (zI12) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$7$1 menuComposeScreenKt$MenuComposeScreen$7$14$7$4 = new MenuComposeScreenKt$MenuComposeScreen$7$14$7$1(1, pbVar4, pb.class, "onBrandPageSelected", "onBrandPageSelected(I)V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$7$4);
                                    objU29 = menuComposeScreenKt$MenuComposeScreen$7$14$7$4;
                                } else {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$7$1 menuComposeScreenKt$MenuComposeScreen$7$14$7$5 = new MenuComposeScreenKt$MenuComposeScreen$7$14$7$1(1, pbVar4, pb.class, "onBrandPageSelected", "onBrandPageSelected(I)V", 0);
                                    i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$7$5);
                                    objU29 = menuComposeScreenKt$MenuComposeScreen$7$14$7$5;
                                }
                                l8.d(e0Var3, y2Var3, y2Var8, i19, function116, function117, function118, function119, function1110, function1111, (Function1) ((kotlin.reflect.f) objU29), k0Var, i0Var2, 384);
                                i0Var2 = i0Var2;
                            } else {
                                pbVar4 = pbVar3;
                                i0Var2.j0(746337895);
                            }
                            i0Var2.v();
                            androidx.compose.runtime.w1[] w1VarArr3 = {in.swiggy.android.widget.menu.header.compose.kit.b0.f75488a.c(y2Var9), in.swiggy.android.widget.menu.header.compose.kit.b.a().c(y2VarCollectAsStateWithLifecycle11), in.swiggy.android.widget.menu.filter.badge.compose.u.f75307a.c(in.swiggy.android.widget.menu.filter.badge.compose.u.b(i0Var2))};
                            final in.swiggy.android.widget.compose.factory.a aVar4 = aVar;
                            final Function1 function29 = function5;
                            final Function2 function210 = function2;
                            final androidx.compose.runtime.y2 y2Var17 = y2Var5;
                            pbVar5 = pbVar4;
                            final androidx.compose.runtime.q2 q2Var12 = q2Var3;
                            androidx.compose.runtime.j.b(w1VarArr3, androidx.compose.runtime.internal.g.d(1600354971, new Function2() { // from class: in.swiggy.android.compose.screen.host.ua
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    androidx.compose.ui.q qVarD12;
                                    boolean z19;
                                    androidx.compose.runtime.i0 i0Var9;
                                    androidx.compose.runtime.y2 y2Var18;
                                    boolean z110;
                                    boolean z20;
                                    boolean z21;
                                    boolean z22;
                                    boolean z23;
                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                                    int iIntValue3 = ((Integer) obj4).intValue();
                                    androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar3;
                                    if (i0Var10.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                        androidx.compose.foundation.layout.k0 k0Var2 = androidx.compose.foundation.layout.n2.f3607c;
                                        Object objU412 = i0Var10.U();
                                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                        if (objU412 == w0Var3) {
                                            objU412 = new na(q2Var12, 0);
                                            i0Var10.t0(objU412);
                                        }
                                        androidx.compose.ui.q qVarA8 = androidx.compose.ui.input.nestedscroll.d.a(androidx.compose.foundation.layout.n1.f(k0Var2, (Function1) objU412), dbVar4, null);
                                        androidx.compose.runtime.y2 y2Var19 = y2Var17;
                                        boolean z24 = ((d8) y2Var19.getValue()).f34805a;
                                        androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                                        if (z24) {
                                            i0Var10.j0(2038307871);
                                            i0Var10.s(false);
                                            qVarD12 = nVar3;
                                        } else {
                                            i0Var10.j0(2038386766);
                                            i0Var10.j0(468356887);
                                            in.swiggy.android.dls.compose.theme.w wVar9 = (in.swiggy.android.dls.compose.theme.w) i0Var10.k(in.swiggy.android.dls.compose.theme.i0.b);
                                            i0Var10.s(false);
                                            qVarD12 = androidx.compose.foundation.p.d(nVar3, wVar9.Q1(), androidx.compose.ui.graphics.i0.b);
                                            i0Var10.s(false);
                                        }
                                        androidx.compose.ui.q qVarThen = qVarA8.then(qVarD12);
                                        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                                        androidx.compose.foundation.layout.d dVar4 = androidx.compose.foundation.layout.k.f3587c;
                                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar4, eVar, i0Var10, 0);
                                        int iHashCode4 = Long.hashCode(i0Var10.T);
                                        androidx.compose.runtime.internal.k kVarM4 = i0Var10.m();
                                        androidx.compose.ui.q qVarD13 = androidx.compose.ui.j.d(i0Var10, qVarThen);
                                        androidx.compose.ui.node.g.N0.getClass();
                                        Function0 function211 = androidx.compose.ui.node.f.b;
                                        i0Var10.n0();
                                        if (i0Var10.S) {
                                            i0Var10.l(function211);
                                        } else {
                                            i0Var10.w0();
                                        }
                                        Function2 function212 = androidx.compose.ui.node.f.f7797g;
                                        androidx.compose.runtime.j.r(i0Var10, a0VarA, function212);
                                        Function2 function213 = androidx.compose.ui.node.f.f7796f;
                                        androidx.compose.runtime.j.r(i0Var10, kVarM4, function213);
                                        Integer numValueOf7 = Integer.valueOf(iHashCode4);
                                        Function2 function214 = androidx.compose.ui.node.f.f7800j;
                                        androidx.compose.runtime.j.r(i0Var10, numValueOf7, function214);
                                        Function1 function215 = androidx.compose.ui.node.f.f7801k;
                                        androidx.compose.runtime.j.q(i0Var10, function215);
                                        Function2 function216 = androidx.compose.ui.node.f.f7794d;
                                        androidx.compose.runtime.j.r(i0Var10, qVarD13, function216);
                                        boolean z25 = z13;
                                        pb pbVar16 = pbVar5;
                                        in.swiggy.android.widget.list.paging.j jVar = jVarB;
                                        in.swiggy.android.widget.compose.factory.a aVar5 = aVar4;
                                        float f9 = f3;
                                        Function1 function217 = function29;
                                        androidx.compose.runtime.y2 y2Var110 = y2VarCollectAsStateWithLifecycle13;
                                        androidx.compose.runtime.y2 y2Var111 = y2VarCollectAsStateWithLifecycle4;
                                        androidx.compose.runtime.h1 h1Var10 = h1Var5;
                                        if (z25) {
                                            i0Var10.j0(1569410164);
                                            androidx.compose.runtime.i0 i0Var11 = i0Var10;
                                            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle14 = FlowExtKt.collectAsStateWithLifecycle(pbVar16.g2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var11, 0, 7);
                                            boolean z26 = z18;
                                            boolean z27 = zBooleanValue;
                                            androidx.compose.runtime.y2 y2Var112 = y2VarCollectAsStateWithLifecycle5;
                                            if (z26 || z27 || ((Boolean) y2Var110.getValue()).booleanValue() || ((Boolean) y2Var112.getValue()).booleanValue()) {
                                                y2Var18 = y2Var112;
                                                z110 = false;
                                                i0Var11.j0(1537447645);
                                            } else {
                                                i0Var11.j0(1569435460);
                                                Object objU413 = i0Var11.U();
                                                if (objU413 == w0Var3) {
                                                    objU413 = new y3(g1Var5, 2);
                                                    i0Var11.t0(objU413);
                                                }
                                                y2Var18 = y2Var112;
                                                ag.c(null, (Function1) objU413, androidx.compose.runtime.internal.g.d(1950325595, new h7(1, pbVar16, y2VarCollectAsStateWithLifecycle14), i0Var11), i0Var11, 432, 1);
                                                i0Var11 = i0Var11;
                                                z110 = false;
                                            }
                                            i0Var11.s(z110);
                                            androidx.compose.ui.q qVarA9 = androidx.compose.foundation.layout.b0.a(nVar3);
                                            androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z110);
                                            int iHashCode5 = Long.hashCode(i0Var11.T);
                                            androidx.compose.runtime.internal.k kVarM5 = i0Var11.m();
                                            androidx.compose.ui.q qVarD14 = androidx.compose.ui.j.d(i0Var11, qVarA9);
                                            i0Var11.n0();
                                            if (i0Var11.S) {
                                                i0Var11.l(function211);
                                            } else {
                                                i0Var11.w0();
                                            }
                                            androidx.compose.runtime.j.r(i0Var11, z0VarD4, function212);
                                            androidx.compose.runtime.j.r(i0Var11, kVarM5, function213);
                                            androidx.activity.a.u(iHashCode5, i0Var11, function214, i0Var11, function215);
                                            androidx.compose.runtime.j.r(i0Var11, qVarD14, function216);
                                            androidx.compose.runtime.i0 i0Var12 = i0Var11;
                                            mb.e(r10, (kotlinx.collections.immutable.b) y2Var111.getValue(), jVar, ((Boolean) y2Var110.getValue()).booleanValue() || ((Boolean) ((androidx.compose.runtime.w2) h1Var10).getValue()).booleanValue(), aVar5, k0Var2, false, ((d8) y2Var19.getValue()).f34805a, !((d8) y2Var19.getValue()).f34805a, !((d8) y2Var19.getValue()).f34805a, f9, i12, function13, function217, i0Var12, 229376, 384, 64);
                                            i0Var9 = i0Var12;
                                            if (z27 || ((Boolean) y2Var110.getValue()).booleanValue()) {
                                                z20 = false;
                                                z21 = true;
                                                i0Var9.j0(-1536043042);
                                            } else {
                                                i0Var9.j0(-1501970694);
                                                Function2 function218 = function210;
                                                boolean zG13 = i0Var9.g(function218);
                                                Object objU52 = i0Var9.U();
                                                if (zG13 || objU52 == w0Var3) {
                                                    objU52 = new ka(2, function218);
                                                    i0Var9.t0(objU52);
                                                }
                                                androidx.compose.ui.q qVarThen2 = androidx.compose.foundation.layout.w.f3660a.a(nVar3, androidx.compose.ui.b.b).then(in.swiggy.android.widget.compose.kit.e.g(true, (Function1) objU52, i0Var9, 6));
                                                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar4, eVar, i0Var9, 0);
                                                int iHashCode6 = Long.hashCode(i0Var9.T);
                                                androidx.compose.runtime.internal.k kVarM6 = i0Var9.m();
                                                androidx.compose.ui.q qVarD15 = androidx.compose.ui.j.d(i0Var9, qVarThen2);
                                                i0Var9.n0();
                                                if (i0Var9.S) {
                                                    i0Var9.l(function211);
                                                } else {
                                                    i0Var9.w0();
                                                }
                                                androidx.compose.runtime.j.r(i0Var9, a0VarA2, function212);
                                                androidx.compose.runtime.j.r(i0Var9, kVarM6, function213);
                                                androidx.activity.a.u(iHashCode6, i0Var9, function214, i0Var9, function215);
                                                androidx.compose.runtime.j.r(i0Var9, qVarD15, function216);
                                                boolean zBooleanValue2 = ((Boolean) y2Var18.getValue()).booleanValue();
                                                androidx.compose.runtime.h1 h1Var11 = h1Var3;
                                                if (zBooleanValue2 && ((xf) h1Var11.getValue()).f35914a) {
                                                    i0Var9.j0(-717037648);
                                                    ag.c(null, null, androidx.compose.runtime.internal.g.d(210980836, new oa(pbVar16, y2VarCollectAsStateWithLifecycle14, y2VarCollectAsStateWithLifecycle9, h1Var11), i0Var9), i0Var9, 384, 3);
                                                    i0Var9 = i0Var9;
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                    i0Var9.j0(-751919313);
                                                }
                                                i0Var9.s(z22);
                                                boolean z28 = ((xf) h1Var11.getValue()).f35916d;
                                                in.swiggy.android.widget.compose.kit.h0 h0Var2 = h0Var;
                                                if (!z28 || h0Var2 == null) {
                                                    if (((xf) h1Var11.getValue()).f35917e != null || (((xf) h1Var11.getValue()).f35916d && h0Var2 != null)) {
                                                        z23 = false;
                                                        i0Var9.j0(-751919313);
                                                    } else {
                                                        i0Var9.j0(-714491587);
                                                        z23 = false;
                                                        kc.h(i0Var9, 0);
                                                    }
                                                    i0Var9.s(z23);
                                                } else {
                                                    i0Var9.j0(-715203688);
                                                    boolean z29 = ((xf) h1Var11.getValue()).f35917e == null;
                                                    Object objU53 = i0Var9.U();
                                                    if (objU53 == w0Var3) {
                                                        objU53 = new y3(g1Var3, 3);
                                                        i0Var9.t0(objU53);
                                                    }
                                                    ag.b(h0Var2, aVar5, z29, (Function1) objU53, i0Var9, 3136);
                                                    i0Var9.s(false);
                                                }
                                                String str2 = ((xf) h1Var11.getValue()).f35917e;
                                                androidx.compose.runtime.y2 y2Var113 = y2VarCollectAsStateWithLifecycle;
                                                if (str2 == null || ((vf) y2Var113.getValue()).f35810a) {
                                                    str2 = null;
                                                }
                                                Object objU54 = i0Var9.U();
                                                if (objU54 == w0Var3) {
                                                    objU54 = new y3(g1Var2, 4);
                                                    i0Var9.t0(objU54);
                                                }
                                                kc.a(str2, (Function1) objU54, null, i0Var9, 48);
                                                if (((Boolean) y2Var18.getValue()).booleanValue() && !((vf) y2Var113.getValue()).f35810a && ((xf) h1Var11.getValue()).f35915c) {
                                                    i0Var9.j0(-713301497);
                                                    z20 = false;
                                                    ag.d(i0Var9, 0);
                                                } else {
                                                    z20 = false;
                                                    i0Var9.j0(-751919313);
                                                }
                                                i0Var9.s(z20);
                                                z21 = true;
                                                i0Var9.s(true);
                                            }
                                            i0Var9.s(z20);
                                            i0Var9.s(z21);
                                            i0Var9.s(z20);
                                            z19 = true;
                                        } else {
                                            i0Var10.j0(1576333239);
                                            z19 = true;
                                            mb.e(pbVar16, (kotlinx.collections.immutable.b) y2Var111.getValue(), jVar, ((Boolean) y2Var110.getValue()).booleanValue() || ((Boolean) ((androidx.compose.runtime.w2) h1Var10).getValue()).booleanValue(), aVar5, androidx.compose.foundation.layout.b0.a(nVar3), false, ((d8) y2Var19.getValue()).f34805a, !((d8) y2Var19.getValue()).f34805a, !((d8) y2Var19.getValue()).f34805a, f9, 0, null, function217, i0Var10, MessageValidator.MAX_MESSAGE_LEN, 0, 6208);
                                            i0Var9 = i0Var10;
                                            i0Var9.s(false);
                                        }
                                        i0Var9.s(z19);
                                    } else {
                                        i0Var10.c0();
                                    }
                                    return Unit.f87273a;
                                }
                            }, i0Var2), i0Var2, 56);
                            androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6885h;
                            androidx.compose.foundation.layout.w wVar9 = androidx.compose.foundation.layout.w.f3660a;
                            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                            androidx.compose.ui.q qVarG3 = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(wVar9.a(nVar3, gVar3), 1.0f), fN1);
                            int i110 = androidx.compose.ui.graphics.a0.f7016l;
                            androidx.compose.ui.q qVarD12 = androidx.compose.foundation.p.d(qVarG3, com.google.android.material.shape.e.w(), androidx.compose.ui.graphics.i0.b);
                            objU16 = i0Var2.U();
                            if (objU16 == w0Var) {
                                objU16 = new a8(19);
                                i0Var2.t0(objU16);
                            }
                            androidx.compose.foundation.layout.r.a(androidx.compose.ui.layout.f0.h(qVarD12, (Function1) objU16), i0Var2, 0);
                            boolean zB3 = mb.b(y2VarCollectAsStateWithLifecycle).b();
                            androidx.compose.ui.q qVarD13 = androidx.compose.foundation.layout.n2.d(nVar3);
                            Unit unit3 = Unit.f87273a;
                            objU17 = i0Var2.U();
                            if (objU17 == w0Var) {
                                objU17 = cb.f34749a;
                                i0Var2.t0(objU17);
                            }
                            androidx.compose.ui.q qVarA8 = androidx.compose.ui.input.pointer.f0.a(qVarD13, unit3, (PointerInputEventHandler) objU17);
                            androidx.compose.animation.core.w1 w1VarI9 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, s0.f35545f, 2);
                            objU18 = i0Var2.U();
                            if (objU18 == w0Var) {
                                objU18 = new a8(20);
                                i0Var2.t0(objU18);
                            }
                            androidx.compose.animation.f0 f0VarP5 = androidx.compose.animation.c0.p(w1VarI9, (Function1) objU18);
                            androidx.compose.animation.core.w1 w1VarI10 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, s0.f35546g, 2);
                            objU19 = i0Var2.U();
                            if (objU19 == w0Var) {
                                objU19 = new a8(20);
                                i0Var2.t0(objU19);
                            }
                            androidx.compose.runtime.i0 i0Var9 = i0Var2;
                            androidx.compose.animation.o.d(zB3, qVarA8, f0VarP5, androidx.compose.animation.c0.s(w1VarI10, (Function1) objU19), null, androidx.compose.runtime.internal.g.d(-1169567869, new za(pbVar5, aVar4, y2VarCollectAsStateWithLifecycle, y2VarCollectAsStateWithLifecycle2, y2VarCollectAsStateWithLifecycle3), i0Var2), i0Var9, 200064, 16);
                            i0Var3 = i0Var9;
                            if (mb.b(y2VarCollectAsStateWithLifecycle).b()) {
                                pbVar6 = pbVar5;
                                i0Var3.j0(746337895);
                            } else {
                                pbVar6 = pbVar5;
                                i0Var3.j0(746337895);
                            }
                            i0Var3.v();
                            str = (String) y2VarCollectAsStateWithLifecycle8.getValue();
                            if (str != null) {
                                str = null;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                i0Var3.j0(790093557);
                                i0Var3.v();
                                pbVar7 = pbVar6;
                                i8 = 6;
                                wVar = null;
                            } else {
                                i0Var3.j0(790093558);
                                zI5 = i0Var3.i(pbVar6);
                                objU20 = i0Var3.U();
                                if (zI5) {
                                    pbVar7 = pbVar6;
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$19$1$4 = new MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1(0, pbVar7, pb.class, "onEoUnlockAnimationFinished", "onEoUnlockAnimationFinished()V", 0);
                                    i0Var3.t0(menuComposeScreenKt$MenuComposeScreen$7$14$19$1$4);
                                    objU20 = menuComposeScreenKt$MenuComposeScreen$7$14$19$1$4;
                                } else {
                                    pbVar7 = pbVar6;
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$19$1$5 = new MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1(0, pbVar7, pb.class, "onEoUnlockAnimationFinished", "onEoUnlockAnimationFinished()V", 0);
                                    i0Var3.t0(menuComposeScreenKt$MenuComposeScreen$7$14$19$1$5);
                                    objU20 = menuComposeScreenKt$MenuComposeScreen$7$14$19$1$5;
                                }
                                i8 = 6;
                                wVar = null;
                                s0.j(str, (Function0) ((kotlin.reflect.f) objU20), null, i0Var3, 6);
                                i0Var3.v();
                            }
                            androidx.compose.ui.q qVarA9 = wVar9.a(nVar3, gVar3);
                            androidx.compose.animation.core.w1 w1VarI11 = androidx.compose.animation.core.c.i(220, 0, wVar, i8);
                            objU21 = i0Var3.U();
                            if (objU21 == w0Var) {
                                i9 = 20;
                                objU21 = new a8(20);
                                i0Var3.t0(objU21);
                            } else {
                                i9 = 20;
                            }
                            androidx.compose.animation.f0 f0VarP6 = androidx.compose.animation.c0.p(w1VarI11, (Function1) objU21);
                            androidx.compose.animation.core.w1 w1VarI12 = androidx.compose.animation.core.c.i(240, 0, wVar, i8);
                            objU22 = i0Var3.U();
                            if (objU22 == w0Var) {
                                objU22 = new a8(i9);
                                i0Var3.t0(objU22);
                            }
                            androidx.compose.animation.g0 g0VarS3 = androidx.compose.animation.c0.s(w1VarI12, (Function1) objU22);
                            final Function1 function211 = function3;
                            androidx.compose.runtime.internal.f fVarD3 = androidx.compose.runtime.internal.g.d(2063082988, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.screen.host.bb
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                    ((Integer) obj5).getClass();
                                    ((androidx.compose.animation.p) obj3).getClass();
                                    androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj4);
                                    Function2 function212 = function210;
                                    boolean zG13 = i0Var10.g(function212);
                                    Object objU52 = i0Var10.U();
                                    androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                    if (zG13 || objU52 == w0Var3) {
                                        objU52 = new ka(1, function212);
                                        i0Var10.t0(objU52);
                                    }
                                    androidx.compose.ui.q qVarG4 = in.swiggy.android.widget.compose.kit.e.g(true, (Function1) objU52, i0Var10, 6);
                                    k9 k9Var2 = (k9) y2VarCollectAsStateWithLifecycle7.getValue();
                                    pb pbVar16 = pbVar7;
                                    boolean zI16 = i0Var10.i(pbVar16);
                                    Object objU53 = i0Var10.U();
                                    if (zI16 || objU53 == w0Var3) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$22$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$1$1(0, pbVar16, pb.class, "onCartFooterClick", "onCartFooterClick()V", 0);
                                        i0Var10.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1);
                                        objU53 = menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1;
                                    }
                                    Function0 function213 = (Function0) ((kotlin.reflect.f) objU53);
                                    boolean zI17 = i0Var10.i(pbVar16);
                                    Object objU54 = i0Var10.U();
                                    if (zI17 || objU54 == w0Var3) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$22$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$2$1(0, pbVar16, pb.class, "onViewAllCartsClick", "onViewAllCartsClick()V", 0);
                                        i0Var10.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1);
                                        objU54 = menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1;
                                    }
                                    Function0 function214 = (Function0) ((kotlin.reflect.f) objU54);
                                    boolean zI18 = i0Var10.i(pbVar16);
                                    Object objU55 = i0Var10.U();
                                    if (zI18 || objU55 == w0Var3) {
                                        MenuComposeScreenKt$MenuComposeScreen$7$14$22$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$3$1(0, pbVar16, pb.class, "onCartFooterShown", "onCartFooterShown()V", 0);
                                        i0Var10.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1);
                                        objU55 = menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1;
                                    }
                                    Function0 function215 = (Function0) ((kotlin.reflect.f) objU55);
                                    boolean z19 = ((d8) y2Var17.getValue()).f34805a;
                                    Object objU56 = i0Var10.U();
                                    if (objU56 == w0Var3) {
                                        objU56 = new y3(g1Var6, 1);
                                        i0Var10.t0(objU56);
                                    }
                                    e9.b(k9Var2, function213, function214, function215, function211, z19, androidx.compose.ui.layout.f0.h(androidx.compose.ui.n.b, (Function1) objU56).then(qVarG4), i0Var10, 0);
                                    return Unit.f87273a;
                                }
                            }, i0Var3);
                            androidx.compose.runtime.i0 i0Var10 = i0Var3;
                            androidx.compose.animation.o.d(z5, qVarA9, f0VarP6, g0VarS3, null, fVarD3, i0Var10, 200064, 16);
                            i0Var10.u();
                        } else {
                            w0Var = w0Var2;
                        }
                        MenuComposeScreenKt$MenuComposeScreen$7$2$1 menuComposeScreenKt$MenuComposeScreen$7$2$2 = new MenuComposeScreenKt$MenuComposeScreen$7$2$1(pbVar9, h1VarW4, h1VarW2, h1VarW3, jVarB, h1VarW, dVar2, null);
                        pbVar2 = pbVar9;
                        h1Var2 = h1VarW;
                        dVar = dVar2;
                        i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$2$2);
                        objU2 = menuComposeScreenKt$MenuComposeScreen$7$2$2;
                        androidx.compose.runtime.j.g(i0Var2, pbVar2, (Function2) objU2);
                        zI2 = i0Var2.i(d0Var);
                        objU3 = i0Var2.U();
                        if (zI2) {
                            q2Var = q2Var4;
                            objU3 = new ja(d0Var, h1Var8, q2Var);
                            i0Var2.t0(objU3);
                        } else {
                            q2Var = q2Var4;
                            objU3 = new ja(d0Var, h1Var8, q2Var);
                            i0Var2.t0(objU3);
                        }
                        function7 = (Function2) objU3;
                        zG2 = i0Var2.g(function7);
                        objU4 = i0Var2.U();
                        if (zG2) {
                            objU4 = new ka(0, function7);
                            i0Var2.t0(objU4);
                        } else {
                            objU4 = new ka(0, function7);
                            i0Var2.t0(objU4);
                        }
                        function8 = (Function1) objU4;
                        zH = i0Var2.h(((d8) y2Var7.getValue()).f34805a) | i0Var2.h(((d8) y2Var7.getValue()).b) | i0Var2.d(f5) | i0Var2.g(jVarB.b);
                        Object objU412 = i0Var2.U();
                        if (zH) {
                            q2Var2 = q2Var;
                            pb pbVar16 = pbVar2;
                            y2Var4 = y2Var7;
                            dbVar = new db(f5, y2Var4, q2Var2, h1Var8, function8, function7, pbVar16, jVarB);
                            function9 = function8;
                            pbVar3 = pbVar16;
                            i0Var2.t0(dbVar);
                        } else {
                            q2Var2 = q2Var;
                            pb pbVar17 = pbVar2;
                            y2Var4 = y2Var7;
                            dbVar = new db(f5, y2Var4, q2Var2, h1Var8, function8, function7, pbVar17, jVarB);
                            function9 = function8;
                            pbVar3 = pbVar17;
                            i0Var2.t0(dbVar);
                        }
                        final db dbVar5 = (db) dbVar;
                        Boolean bool5 = (Boolean) y2VarCollectAsStateWithLifecycle5.getValue();
                        bool5.getClass();
                        zG3 = i0Var2.g(y2VarCollectAsStateWithLifecycle5);
                        objU5 = i0Var2.U();
                        if (zG3) {
                            h1Var3 = h1Var;
                            objU5 = new MenuComposeScreenKt$MenuComposeScreen$7$3$1(h1Var3, y2VarCollectAsStateWithLifecycle5, null);
                            i0Var2.t0(objU5);
                        } else {
                            h1Var3 = h1Var;
                            objU5 = new MenuComposeScreenKt$MenuComposeScreen$7$3$1(h1Var3, y2VarCollectAsStateWithLifecycle5, null);
                            i0Var2.t0(objU5);
                        }
                        androidx.compose.runtime.j.g(i0Var2, bool5, (Function2) objU5);
                        Boolean boolValueOf110 = Boolean.valueOf(z6);
                        function10 = function1;
                        zG4 = i0Var2.g(function10) | i0Var2.h(z6);
                        objU6 = i0Var2.U();
                        if (zG4) {
                            objU6 = new MenuComposeScreenKt$MenuComposeScreen$7$4$1(function10, z6, null);
                            i0Var2.t0(objU6);
                        } else {
                            objU6 = new MenuComposeScreenKt$MenuComposeScreen$7$4$1(function10, z6, null);
                            i0Var2.t0(objU6);
                        }
                        androidx.compose.runtime.j.i(boolValueOf110, function10, (Function2) objU6, i0Var2);
                        Boolean boolValueOf111 = Boolean.valueOf(((pc) y2VarCollectAsStateWithLifecycle9.getValue()).f35383c);
                        zG5 = i0Var2.g(y2VarCollectAsStateWithLifecycle9) | i0Var2.g(jVarB);
                        objU7 = i0Var2.U();
                        if (zG5) {
                            objU7 = new MenuComposeScreenKt$MenuComposeScreen$7$5$1(jVarB, y2VarCollectAsStateWithLifecycle9, null);
                            i0Var2.t0(objU7);
                        } else {
                            objU7 = new MenuComposeScreenKt$MenuComposeScreen$7$5$1(jVarB, y2VarCollectAsStateWithLifecycle9, null);
                            i0Var2.t0(objU7);
                        }
                        androidx.compose.runtime.j.g(i0Var2, boolValueOf111, (Function2) objU7);
                        Boolean boolValueOf112 = Boolean.valueOf(z7);
                        zH2 = i0Var2.h(z7) | i0Var2.g(jVarB);
                        objU8 = i0Var2.U();
                        if (zH2) {
                            objU8 = new MenuComposeScreenKt$MenuComposeScreen$7$6$1(z7, jVarB, null);
                            i0Var2.t0(objU8);
                        } else {
                            objU8 = new MenuComposeScreenKt$MenuComposeScreen$7$6$1(z7, jVarB, null);
                            i0Var2.t0(objU8);
                        }
                        androidx.compose.runtime.j.g(i0Var2, boolValueOf112, (Function2) objU8);
                        g1Var = pbVar3.V;
                        Integer numValueOf7 = Integer.valueOf(((androidx.compose.runtime.s2) g1Var).i());
                        zG6 = i0Var2.g(g1Var) | i0Var2.g(jVarB);
                        objU9 = i0Var2.U();
                        if (zG6) {
                            objU9 = new MenuComposeScreenKt$MenuComposeScreen$7$7$1(jVarB, g1Var, null);
                            i0Var2.t0(objU9);
                        } else {
                            objU9 = new MenuComposeScreenKt$MenuComposeScreen$7$7$1(jVarB, g1Var, null);
                            i0Var2.t0(objU9);
                        }
                        androidx.compose.runtime.j.g(i0Var2, numValueOf7, (Function2) objU9);
                        Boolean boolValueOf113 = Boolean.valueOf(((d8) y2Var4.getValue()).b);
                        Float fValueOf4 = Float.valueOf(f5);
                        zD = i0Var2.d(f5) | i0Var2.g(function9) | i0Var2.g(y2Var4);
                        objU10 = i0Var2.U();
                        if (zD) {
                            androidx.compose.runtime.y2 y2Var18 = y2Var4;
                            androidx.compose.runtime.q2 q2Var13 = q2Var2;
                            MenuComposeScreenKt$MenuComposeScreen$7$8$1 menuComposeScreenKt$MenuComposeScreen$7$8$6 = new MenuComposeScreenKt$MenuComposeScreen$7$8$1(f5, function9, q2Var13, y2Var18, null);
                            q2Var3 = q2Var13;
                            y2Var5 = y2Var18;
                            i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$8$6);
                            objU10 = menuComposeScreenKt$MenuComposeScreen$7$8$6;
                        } else {
                            androidx.compose.runtime.y2 y2Var19 = y2Var4;
                            androidx.compose.runtime.q2 q2Var14 = q2Var2;
                            MenuComposeScreenKt$MenuComposeScreen$7$8$1 menuComposeScreenKt$MenuComposeScreen$7$8$7 = new MenuComposeScreenKt$MenuComposeScreen$7$8$1(f5, function9, q2Var14, y2Var19, null);
                            q2Var3 = q2Var14;
                            y2Var5 = y2Var19;
                            i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$8$7);
                            objU10 = menuComposeScreenKt$MenuComposeScreen$7$8$7;
                        }
                        androidx.compose.runtime.j.i(boolValueOf113, fValueOf4, (Function2) objU10, i0Var2);
                        Boolean boolValueOf114 = Boolean.valueOf(((vf) y2VarCollectAsStateWithLifecycle.getValue()).f35810a);
                        zG7 = i0Var2.g(y2VarCollectAsStateWithLifecycle) | i0Var2.i(pbVar3);
                        objU11 = i0Var2.U();
                        if (zG7) {
                            objU11 = new MenuComposeScreenKt$MenuComposeScreen$7$9$1(pbVar3, y2VarCollectAsStateWithLifecycle, null);
                            i0Var2.t0(objU11);
                        } else {
                            objU11 = new MenuComposeScreenKt$MenuComposeScreen$7$9$1(pbVar3, y2VarCollectAsStateWithLifecycle, null);
                            i0Var2.t0(objU11);
                        }
                        androidx.compose.runtime.j.g(i0Var2, boolValueOf114, (Function2) objU11);
                        if (((d8) y2Var5.getValue()).b) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        zI3 = i0Var2.i(pbVar3);
                        objU12 = i0Var2.U();
                        if (zI3) {
                            i7 = 0;
                            objU12 = new la(pbVar3, 0);
                            i0Var2.t0(objU12);
                        } else {
                            i7 = 0;
                            objU12 = new la(pbVar3, 0);
                            i0Var2.t0(objU12);
                        }
                        coil3.svg.internal.a.a(z8, (Function0) objU12, i0Var2, i7, i7);
                        if (((wb) y2VarCollectAsStateWithLifecycle10.getValue()).b) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        zI4 = i0Var2.i(pbVar3);
                        objU13 = i0Var2.U();
                        if (zI4) {
                            objU13 = new la(pbVar3, 1);
                            i0Var2.t0(objU13);
                        } else {
                            objU13 = new la(pbVar3, 1);
                            i0Var2.t0(objU13);
                        }
                        coil3.svg.internal.a.a(z9, (Function0) objU13, i0Var2, 0, 0);
                        k0Var = androidx.compose.foundation.layout.n2.f3607c;
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar10 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var2);
                        i0Var2.s(false);
                        androidx.compose.ui.q qVarD14 = androidx.compose.foundation.p.d(k0Var, wVar10.Q1(), androidx.compose.ui.graphics.i0.b);
                        objU14 = i0Var2.U();
                        if (objU14 == w0Var) {
                            objU14 = new t6(4, h1Var7);
                            i0Var2.t0(objU14);
                        }
                        androidx.compose.ui.q qVarH4 = androidx.compose.ui.layout.f0.h(qVarD14, (Function1) objU14);
                        function11 = function0;
                        zG8 = i0Var2.g(function11);
                        objU15 = i0Var2.U();
                        if (zG8) {
                            objU15 = new me(function11, 3);
                            i0Var2.t0(objU15);
                        } else {
                            objU15 = new me(function11, 3);
                            i0Var2.t0(objU15);
                        }
                        androidx.compose.ui.q qVarA10 = androidx.compose.ui.input.pointer.f0.a(qVarH4, function11, (PointerInputEventHandler) objU15);
                        androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode4 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                        androidx.compose.ui.q qVarD15 = androidx.compose.ui.j.d(i0Var2, qVarA10);
                        androidx.compose.ui.node.g.N0.getClass();
                        function12 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function12);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD4, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM4, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD15, androidx.compose.ui.node.f.f7794d);
                        if (((d8) y2Var5.getValue()).f34805a) {
                            i0Var2.j0(776282841);
                            kotlinx.coroutines.flow.e0 e0Var4 = pbVar3.s2;
                            int i111 = ((d8) y2Var5.getValue()).f34806c;
                            zI6 = i0Var2.i(pbVar3);
                            objU23 = i0Var2.U();
                            if (zI6) {
                                pbVar4 = pbVar3;
                                MenuComposeScreenKt$MenuComposeScreen$7$14$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$1$6 = new MenuComposeScreenKt$MenuComposeScreen$7$14$1$1(2, pbVar4, pb.class, "onBrandPageAssetReady", "onBrandPageAssetReady(ILjava/lang/Long;)V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$1$6);
                                objU23 = menuComposeScreenKt$MenuComposeScreen$7$14$1$6;
                            } else {
                                pbVar4 = pbVar3;
                                MenuComposeScreenKt$MenuComposeScreen$7$14$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$1$7 = new MenuComposeScreenKt$MenuComposeScreen$7$14$1$1(2, pbVar4, pb.class, "onBrandPageAssetReady", "onBrandPageAssetReady(ILjava/lang/Long;)V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$1$7);
                                objU23 = menuComposeScreenKt$MenuComposeScreen$7$14$1$7;
                            }
                            Function2 function1112 = (Function2) ((kotlin.reflect.f) objU23);
                            zI7 = i0Var2.i(pbVar4);
                            objU24 = i0Var2.U();
                            if (zI7) {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$2$6 = new MenuComposeScreenKt$MenuComposeScreen$7$14$2$1(0, pbVar4, pb.class, "pauseBrandPages", "pauseBrandPages()V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$2$6);
                                objU24 = menuComposeScreenKt$MenuComposeScreen$7$14$2$6;
                            } else {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$2$7 = new MenuComposeScreenKt$MenuComposeScreen$7$14$2$1(0, pbVar4, pb.class, "pauseBrandPages", "pauseBrandPages()V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$2$7);
                                objU24 = menuComposeScreenKt$MenuComposeScreen$7$14$2$7;
                            }
                            Function0 function1113 = (Function0) ((kotlin.reflect.f) objU24);
                            zI8 = i0Var2.i(pbVar4);
                            objU25 = i0Var2.U();
                            if (zI8) {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$3$6 = new MenuComposeScreenKt$MenuComposeScreen$7$14$3$1(0, pbVar4, pb.class, "resumeBrandPages", "resumeBrandPages()V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$3$6);
                                objU25 = menuComposeScreenKt$MenuComposeScreen$7$14$3$6;
                            } else {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$3$7 = new MenuComposeScreenKt$MenuComposeScreen$7$14$3$1(0, pbVar4, pb.class, "resumeBrandPages", "resumeBrandPages()V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$3$7);
                                objU25 = menuComposeScreenKt$MenuComposeScreen$7$14$3$7;
                            }
                            Function0 function1114 = (Function0) ((kotlin.reflect.f) objU25);
                            zI9 = i0Var2.i(pbVar4);
                            objU26 = i0Var2.U();
                            if (zI9) {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$4$1 menuComposeScreenKt$MenuComposeScreen$7$14$4$6 = new MenuComposeScreenKt$MenuComposeScreen$7$14$4$1(0, pbVar4, pb.class, "showNextBrandPage", "showNextBrandPage()V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$4$6);
                                objU26 = menuComposeScreenKt$MenuComposeScreen$7$14$4$6;
                            } else {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$4$1 menuComposeScreenKt$MenuComposeScreen$7$14$4$7 = new MenuComposeScreenKt$MenuComposeScreen$7$14$4$1(0, pbVar4, pb.class, "showNextBrandPage", "showNextBrandPage()V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$4$7);
                                objU26 = menuComposeScreenKt$MenuComposeScreen$7$14$4$7;
                            }
                            Function0 function1115 = (Function0) ((kotlin.reflect.f) objU26);
                            zI10 = i0Var2.i(pbVar4);
                            objU27 = i0Var2.U();
                            if (zI10) {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$5$1 menuComposeScreenKt$MenuComposeScreen$7$14$5$6 = new MenuComposeScreenKt$MenuComposeScreen$7$14$5$1(0, pbVar4, pb.class, "showPreviousBrandPage", "showPreviousBrandPage()V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$5$6);
                                objU27 = menuComposeScreenKt$MenuComposeScreen$7$14$5$6;
                            } else {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$5$1 menuComposeScreenKt$MenuComposeScreen$7$14$5$7 = new MenuComposeScreenKt$MenuComposeScreen$7$14$5$1(0, pbVar4, pb.class, "showPreviousBrandPage", "showPreviousBrandPage()V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$5$7);
                                objU27 = menuComposeScreenKt$MenuComposeScreen$7$14$5$7;
                            }
                            Function0 function1116 = (Function0) ((kotlin.reflect.f) objU27);
                            zI11 = i0Var2.i(pbVar4);
                            objU28 = i0Var2.U();
                            if (zI11) {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$6$1 menuComposeScreenKt$MenuComposeScreen$7$14$6$6 = new MenuComposeScreenKt$MenuComposeScreen$7$14$6$1(0, pbVar4, pb.class, "onBackPressed", "onBackPressed()V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$6$6);
                                objU28 = menuComposeScreenKt$MenuComposeScreen$7$14$6$6;
                            } else {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$6$1 menuComposeScreenKt$MenuComposeScreen$7$14$6$7 = new MenuComposeScreenKt$MenuComposeScreen$7$14$6$1(0, pbVar4, pb.class, "onBackPressed", "onBackPressed()V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$6$7);
                                objU28 = menuComposeScreenKt$MenuComposeScreen$7$14$6$7;
                            }
                            Function0 function1117 = (Function0) ((kotlin.reflect.f) objU28);
                            zI12 = i0Var2.i(pbVar4);
                            objU29 = i0Var2.U();
                            if (zI12) {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$7$1 menuComposeScreenKt$MenuComposeScreen$7$14$7$6 = new MenuComposeScreenKt$MenuComposeScreen$7$14$7$1(1, pbVar4, pb.class, "onBrandPageSelected", "onBrandPageSelected(I)V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$7$6);
                                objU29 = menuComposeScreenKt$MenuComposeScreen$7$14$7$6;
                            } else {
                                MenuComposeScreenKt$MenuComposeScreen$7$14$7$1 menuComposeScreenKt$MenuComposeScreen$7$14$7$7 = new MenuComposeScreenKt$MenuComposeScreen$7$14$7$1(1, pbVar4, pb.class, "onBrandPageSelected", "onBrandPageSelected(I)V", 0);
                                i0Var2.t0(menuComposeScreenKt$MenuComposeScreen$7$14$7$7);
                                objU29 = menuComposeScreenKt$MenuComposeScreen$7$14$7$7;
                            }
                            l8.d(e0Var4, y2Var3, y2Var8, i111, function1112, function1113, function1114, function1115, function1116, function1117, (Function1) ((kotlin.reflect.f) objU29), k0Var, i0Var2, 384);
                            i0Var2 = i0Var2;
                        } else {
                            pbVar4 = pbVar3;
                            i0Var2.j0(746337895);
                        }
                        i0Var2.v();
                        androidx.compose.runtime.w1[] w1VarArr4 = {in.swiggy.android.widget.menu.header.compose.kit.b0.f75488a.c(y2Var9), in.swiggy.android.widget.menu.header.compose.kit.b.a().c(y2VarCollectAsStateWithLifecycle11), in.swiggy.android.widget.menu.filter.badge.compose.u.f75307a.c(in.swiggy.android.widget.menu.filter.badge.compose.u.b(i0Var2))};
                        final in.swiggy.android.widget.compose.factory.a aVar5 = aVar;
                        final Function1 function212 = function5;
                        final Function2 function213 = function2;
                        final androidx.compose.runtime.y2 y2Var110 = y2Var5;
                        pbVar5 = pbVar4;
                        final androidx.compose.runtime.q2 q2Var15 = q2Var3;
                        androidx.compose.runtime.j.b(w1VarArr4, androidx.compose.runtime.internal.g.d(1600354971, new Function2() { // from class: in.swiggy.android.compose.screen.host.ua
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                androidx.compose.ui.q qVarD16;
                                boolean z19;
                                androidx.compose.runtime.i0 i0Var11;
                                androidx.compose.runtime.y2 y2Var111;
                                boolean z110;
                                boolean z20;
                                boolean z21;
                                boolean z22;
                                boolean z23;
                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                                int iIntValue3 = ((Integer) obj4).intValue();
                                androidx.compose.runtime.i0 i0Var12 = (androidx.compose.runtime.i0) mVar3;
                                if (i0Var12.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    androidx.compose.foundation.layout.k0 k0Var2 = androidx.compose.foundation.layout.n2.f3607c;
                                    Object objU413 = i0Var12.U();
                                    androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                    if (objU413 == w0Var3) {
                                        objU413 = new na(q2Var15, 0);
                                        i0Var12.t0(objU413);
                                    }
                                    androidx.compose.ui.q qVarA11 = androidx.compose.ui.input.nestedscroll.d.a(androidx.compose.foundation.layout.n1.f(k0Var2, (Function1) objU413), dbVar5, null);
                                    androidx.compose.runtime.y2 y2Var112 = y2Var110;
                                    boolean z24 = ((d8) y2Var112.getValue()).f34805a;
                                    androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
                                    if (z24) {
                                        i0Var12.j0(2038307871);
                                        i0Var12.s(false);
                                        qVarD16 = nVar4;
                                    } else {
                                        i0Var12.j0(2038386766);
                                        i0Var12.j0(468356887);
                                        in.swiggy.android.dls.compose.theme.w wVar11 = (in.swiggy.android.dls.compose.theme.w) i0Var12.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var12.s(false);
                                        qVarD16 = androidx.compose.foundation.p.d(nVar4, wVar11.Q1(), androidx.compose.ui.graphics.i0.b);
                                        i0Var12.s(false);
                                    }
                                    androidx.compose.ui.q qVarThen = qVarA11.then(qVarD16);
                                    androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                                    androidx.compose.foundation.layout.d dVar4 = androidx.compose.foundation.layout.k.f3587c;
                                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar4, eVar, i0Var12, 0);
                                    int iHashCode5 = Long.hashCode(i0Var12.T);
                                    androidx.compose.runtime.internal.k kVarM5 = i0Var12.m();
                                    androidx.compose.ui.q qVarD17 = androidx.compose.ui.j.d(i0Var12, qVarThen);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function214 = androidx.compose.ui.node.f.b;
                                    i0Var12.n0();
                                    if (i0Var12.S) {
                                        i0Var12.l(function214);
                                    } else {
                                        i0Var12.w0();
                                    }
                                    Function2 function215 = androidx.compose.ui.node.f.f7797g;
                                    androidx.compose.runtime.j.r(i0Var12, a0VarA, function215);
                                    Function2 function216 = androidx.compose.ui.node.f.f7796f;
                                    androidx.compose.runtime.j.r(i0Var12, kVarM5, function216);
                                    Integer numValueOf8 = Integer.valueOf(iHashCode5);
                                    Function2 function217 = androidx.compose.ui.node.f.f7800j;
                                    androidx.compose.runtime.j.r(i0Var12, numValueOf8, function217);
                                    Function1 function218 = androidx.compose.ui.node.f.f7801k;
                                    androidx.compose.runtime.j.q(i0Var12, function218);
                                    Function2 function219 = androidx.compose.ui.node.f.f7794d;
                                    androidx.compose.runtime.j.r(i0Var12, qVarD17, function219);
                                    boolean z25 = z13;
                                    pb pbVar18 = pbVar5;
                                    in.swiggy.android.widget.list.paging.j jVar = jVarB;
                                    in.swiggy.android.widget.compose.factory.a aVar6 = aVar5;
                                    float f9 = f3;
                                    Function1 function2110 = function212;
                                    androidx.compose.runtime.y2 y2Var113 = y2VarCollectAsStateWithLifecycle13;
                                    androidx.compose.runtime.y2 y2Var114 = y2VarCollectAsStateWithLifecycle4;
                                    androidx.compose.runtime.h1 h1Var10 = h1Var5;
                                    if (z25) {
                                        i0Var12.j0(1569410164);
                                        androidx.compose.runtime.i0 i0Var13 = i0Var12;
                                        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle14 = FlowExtKt.collectAsStateWithLifecycle(pbVar18.g2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var13, 0, 7);
                                        boolean z26 = z18;
                                        boolean z27 = zBooleanValue;
                                        androidx.compose.runtime.y2 y2Var115 = y2VarCollectAsStateWithLifecycle5;
                                        if (z26 || z27 || ((Boolean) y2Var113.getValue()).booleanValue() || ((Boolean) y2Var115.getValue()).booleanValue()) {
                                            y2Var111 = y2Var115;
                                            z110 = false;
                                            i0Var13.j0(1537447645);
                                        } else {
                                            i0Var13.j0(1569435460);
                                            Object objU414 = i0Var13.U();
                                            if (objU414 == w0Var3) {
                                                objU414 = new y3(g1Var5, 2);
                                                i0Var13.t0(objU414);
                                            }
                                            y2Var111 = y2Var115;
                                            ag.c(null, (Function1) objU414, androidx.compose.runtime.internal.g.d(1950325595, new h7(1, pbVar18, y2VarCollectAsStateWithLifecycle14), i0Var13), i0Var13, 432, 1);
                                            i0Var13 = i0Var13;
                                            z110 = false;
                                        }
                                        i0Var13.s(z110);
                                        androidx.compose.ui.q qVarA12 = androidx.compose.foundation.layout.b0.a(nVar4);
                                        androidx.compose.ui.layout.z0 z0VarD5 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z110);
                                        int iHashCode6 = Long.hashCode(i0Var13.T);
                                        androidx.compose.runtime.internal.k kVarM6 = i0Var13.m();
                                        androidx.compose.ui.q qVarD18 = androidx.compose.ui.j.d(i0Var13, qVarA12);
                                        i0Var13.n0();
                                        if (i0Var13.S) {
                                            i0Var13.l(function214);
                                        } else {
                                            i0Var13.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var13, z0VarD5, function215);
                                        androidx.compose.runtime.j.r(i0Var13, kVarM6, function216);
                                        androidx.activity.a.u(iHashCode6, i0Var13, function217, i0Var13, function218);
                                        androidx.compose.runtime.j.r(i0Var13, qVarD18, function219);
                                        androidx.compose.runtime.i0 i0Var14 = i0Var13;
                                        mb.e(r10, (kotlinx.collections.immutable.b) y2Var114.getValue(), jVar, ((Boolean) y2Var113.getValue()).booleanValue() || ((Boolean) ((androidx.compose.runtime.w2) h1Var10).getValue()).booleanValue(), aVar6, k0Var2, false, ((d8) y2Var112.getValue()).f34805a, !((d8) y2Var112.getValue()).f34805a, !((d8) y2Var112.getValue()).f34805a, f9, i12, function13, function2110, i0Var14, 229376, 384, 64);
                                        i0Var11 = i0Var14;
                                        if (z27 || ((Boolean) y2Var113.getValue()).booleanValue()) {
                                            z20 = false;
                                            z21 = true;
                                            i0Var11.j0(-1536043042);
                                        } else {
                                            i0Var11.j0(-1501970694);
                                            Function2 function2111 = function213;
                                            boolean zG13 = i0Var11.g(function2111);
                                            Object objU52 = i0Var11.U();
                                            if (zG13 || objU52 == w0Var3) {
                                                objU52 = new ka(2, function2111);
                                                i0Var11.t0(objU52);
                                            }
                                            androidx.compose.ui.q qVarThen2 = androidx.compose.foundation.layout.w.f3660a.a(nVar4, androidx.compose.ui.b.b).then(in.swiggy.android.widget.compose.kit.e.g(true, (Function1) objU52, i0Var11, 6));
                                            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar4, eVar, i0Var11, 0);
                                            int iHashCode7 = Long.hashCode(i0Var11.T);
                                            androidx.compose.runtime.internal.k kVarM7 = i0Var11.m();
                                            androidx.compose.ui.q qVarD19 = androidx.compose.ui.j.d(i0Var11, qVarThen2);
                                            i0Var11.n0();
                                            if (i0Var11.S) {
                                                i0Var11.l(function214);
                                            } else {
                                                i0Var11.w0();
                                            }
                                            androidx.compose.runtime.j.r(i0Var11, a0VarA2, function215);
                                            androidx.compose.runtime.j.r(i0Var11, kVarM7, function216);
                                            androidx.activity.a.u(iHashCode7, i0Var11, function217, i0Var11, function218);
                                            androidx.compose.runtime.j.r(i0Var11, qVarD19, function219);
                                            boolean zBooleanValue2 = ((Boolean) y2Var111.getValue()).booleanValue();
                                            androidx.compose.runtime.h1 h1Var11 = h1Var3;
                                            if (zBooleanValue2 && ((xf) h1Var11.getValue()).f35914a) {
                                                i0Var11.j0(-717037648);
                                                ag.c(null, null, androidx.compose.runtime.internal.g.d(210980836, new oa(pbVar18, y2VarCollectAsStateWithLifecycle14, y2VarCollectAsStateWithLifecycle9, h1Var11), i0Var11), i0Var11, 384, 3);
                                                i0Var11 = i0Var11;
                                                z22 = false;
                                            } else {
                                                z22 = false;
                                                i0Var11.j0(-751919313);
                                            }
                                            i0Var11.s(z22);
                                            boolean z28 = ((xf) h1Var11.getValue()).f35916d;
                                            in.swiggy.android.widget.compose.kit.h0 h0Var2 = h0Var;
                                            if (!z28 || h0Var2 == null) {
                                                if (((xf) h1Var11.getValue()).f35917e != null || (((xf) h1Var11.getValue()).f35916d && h0Var2 != null)) {
                                                    z23 = false;
                                                    i0Var11.j0(-751919313);
                                                } else {
                                                    i0Var11.j0(-714491587);
                                                    z23 = false;
                                                    kc.h(i0Var11, 0);
                                                }
                                                i0Var11.s(z23);
                                            } else {
                                                i0Var11.j0(-715203688);
                                                boolean z29 = ((xf) h1Var11.getValue()).f35917e == null;
                                                Object objU53 = i0Var11.U();
                                                if (objU53 == w0Var3) {
                                                    objU53 = new y3(g1Var3, 3);
                                                    i0Var11.t0(objU53);
                                                }
                                                ag.b(h0Var2, aVar6, z29, (Function1) objU53, i0Var11, 3136);
                                                i0Var11.s(false);
                                            }
                                            String str2 = ((xf) h1Var11.getValue()).f35917e;
                                            androidx.compose.runtime.y2 y2Var116 = y2VarCollectAsStateWithLifecycle;
                                            if (str2 == null || ((vf) y2Var116.getValue()).f35810a) {
                                                str2 = null;
                                            }
                                            Object objU54 = i0Var11.U();
                                            if (objU54 == w0Var3) {
                                                objU54 = new y3(g1Var2, 4);
                                                i0Var11.t0(objU54);
                                            }
                                            kc.a(str2, (Function1) objU54, null, i0Var11, 48);
                                            if (((Boolean) y2Var111.getValue()).booleanValue() && !((vf) y2Var116.getValue()).f35810a && ((xf) h1Var11.getValue()).f35915c) {
                                                i0Var11.j0(-713301497);
                                                z20 = false;
                                                ag.d(i0Var11, 0);
                                            } else {
                                                z20 = false;
                                                i0Var11.j0(-751919313);
                                            }
                                            i0Var11.s(z20);
                                            z21 = true;
                                            i0Var11.s(true);
                                        }
                                        i0Var11.s(z20);
                                        i0Var11.s(z21);
                                        i0Var11.s(z20);
                                        z19 = true;
                                    } else {
                                        i0Var12.j0(1576333239);
                                        z19 = true;
                                        mb.e(pbVar18, (kotlinx.collections.immutable.b) y2Var114.getValue(), jVar, ((Boolean) y2Var113.getValue()).booleanValue() || ((Boolean) ((androidx.compose.runtime.w2) h1Var10).getValue()).booleanValue(), aVar6, androidx.compose.foundation.layout.b0.a(nVar4), false, ((d8) y2Var112.getValue()).f34805a, !((d8) y2Var112.getValue()).f34805a, !((d8) y2Var112.getValue()).f34805a, f9, 0, null, function2110, i0Var12, MessageValidator.MAX_MESSAGE_LEN, 0, 6208);
                                        i0Var11 = i0Var12;
                                        i0Var11.s(false);
                                    }
                                    i0Var11.s(z19);
                                } else {
                                    i0Var12.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var2), i0Var2, 56);
                        androidx.compose.ui.g gVar4 = androidx.compose.ui.b.f6885h;
                        androidx.compose.foundation.layout.w wVar11 = androidx.compose.foundation.layout.w.f3660a;
                        androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarG4 = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(wVar11.a(nVar4, gVar4), 1.0f), fN1);
                        int i112 = androidx.compose.ui.graphics.a0.f7016l;
                        androidx.compose.ui.q qVarD16 = androidx.compose.foundation.p.d(qVarG4, com.google.android.material.shape.e.w(), androidx.compose.ui.graphics.i0.b);
                        objU16 = i0Var2.U();
                        if (objU16 == w0Var) {
                            objU16 = new a8(19);
                            i0Var2.t0(objU16);
                        }
                        androidx.compose.foundation.layout.r.a(androidx.compose.ui.layout.f0.h(qVarD16, (Function1) objU16), i0Var2, 0);
                        boolean zB4 = mb.b(y2VarCollectAsStateWithLifecycle).b();
                        androidx.compose.ui.q qVarD17 = androidx.compose.foundation.layout.n2.d(nVar4);
                        Unit unit4 = Unit.f87273a;
                        objU17 = i0Var2.U();
                        if (objU17 == w0Var) {
                            objU17 = cb.f34749a;
                            i0Var2.t0(objU17);
                        }
                        androidx.compose.ui.q qVarA11 = androidx.compose.ui.input.pointer.f0.a(qVarD17, unit4, (PointerInputEventHandler) objU17);
                        androidx.compose.animation.core.w1 w1VarI13 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, s0.f35545f, 2);
                        objU18 = i0Var2.U();
                        if (objU18 == w0Var) {
                            objU18 = new a8(20);
                            i0Var2.t0(objU18);
                        }
                        androidx.compose.animation.f0 f0VarP7 = androidx.compose.animation.c0.p(w1VarI13, (Function1) objU18);
                        androidx.compose.animation.core.w1 w1VarI14 = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, s0.f35546g, 2);
                        objU19 = i0Var2.U();
                        if (objU19 == w0Var) {
                            objU19 = new a8(20);
                            i0Var2.t0(objU19);
                        }
                        androidx.compose.runtime.i0 i0Var11 = i0Var2;
                        androidx.compose.animation.o.d(zB4, qVarA11, f0VarP7, androidx.compose.animation.c0.s(w1VarI14, (Function1) objU19), null, androidx.compose.runtime.internal.g.d(-1169567869, new za(pbVar5, aVar5, y2VarCollectAsStateWithLifecycle, y2VarCollectAsStateWithLifecycle2, y2VarCollectAsStateWithLifecycle3), i0Var2), i0Var11, 200064, 16);
                        i0Var3 = i0Var11;
                        if (mb.b(y2VarCollectAsStateWithLifecycle).b()) {
                            pbVar6 = pbVar5;
                            i0Var3.j0(746337895);
                        } else {
                            pbVar6 = pbVar5;
                            i0Var3.j0(746337895);
                        }
                        i0Var3.v();
                        str = (String) y2VarCollectAsStateWithLifecycle8.getValue();
                        if (str != null) {
                            str = null;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            i0Var3.j0(790093557);
                            i0Var3.v();
                            pbVar7 = pbVar6;
                            i8 = 6;
                            wVar = null;
                        } else {
                            i0Var3.j0(790093558);
                            zI5 = i0Var3.i(pbVar6);
                            objU20 = i0Var3.U();
                            if (zI5) {
                                pbVar7 = pbVar6;
                                MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$19$1$6 = new MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1(0, pbVar7, pb.class, "onEoUnlockAnimationFinished", "onEoUnlockAnimationFinished()V", 0);
                                i0Var3.t0(menuComposeScreenKt$MenuComposeScreen$7$14$19$1$6);
                                objU20 = menuComposeScreenKt$MenuComposeScreen$7$14$19$1$6;
                            } else {
                                pbVar7 = pbVar6;
                                MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$19$1$7 = new MenuComposeScreenKt$MenuComposeScreen$7$14$19$1$1(0, pbVar7, pb.class, "onEoUnlockAnimationFinished", "onEoUnlockAnimationFinished()V", 0);
                                i0Var3.t0(menuComposeScreenKt$MenuComposeScreen$7$14$19$1$7);
                                objU20 = menuComposeScreenKt$MenuComposeScreen$7$14$19$1$7;
                            }
                            i8 = 6;
                            wVar = null;
                            s0.j(str, (Function0) ((kotlin.reflect.f) objU20), null, i0Var3, 6);
                            i0Var3.v();
                        }
                        androidx.compose.ui.q qVarA12 = wVar11.a(nVar4, gVar4);
                        androidx.compose.animation.core.w1 w1VarI15 = androidx.compose.animation.core.c.i(220, 0, wVar, i8);
                        objU21 = i0Var3.U();
                        if (objU21 == w0Var) {
                            i9 = 20;
                            objU21 = new a8(20);
                            i0Var3.t0(objU21);
                        } else {
                            i9 = 20;
                        }
                        androidx.compose.animation.f0 f0VarP8 = androidx.compose.animation.c0.p(w1VarI15, (Function1) objU21);
                        androidx.compose.animation.core.w1 w1VarI16 = androidx.compose.animation.core.c.i(240, 0, wVar, i8);
                        objU22 = i0Var3.U();
                        if (objU22 == w0Var) {
                            objU22 = new a8(i9);
                            i0Var3.t0(objU22);
                        }
                        androidx.compose.animation.g0 g0VarS4 = androidx.compose.animation.c0.s(w1VarI16, (Function1) objU22);
                        final Function1 function214 = function3;
                        androidx.compose.runtime.internal.f fVarD4 = androidx.compose.runtime.internal.g.d(2063082988, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.screen.host.bb
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                ((Integer) obj5).getClass();
                                ((androidx.compose.animation.p) obj3).getClass();
                                androidx.compose.runtime.i0 i0Var12 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj4);
                                Function2 function215 = function213;
                                boolean zG13 = i0Var12.g(function215);
                                Object objU52 = i0Var12.U();
                                androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                if (zG13 || objU52 == w0Var3) {
                                    objU52 = new ka(1, function215);
                                    i0Var12.t0(objU52);
                                }
                                androidx.compose.ui.q qVarG5 = in.swiggy.android.widget.compose.kit.e.g(true, (Function1) objU52, i0Var12, 6);
                                k9 k9Var2 = (k9) y2VarCollectAsStateWithLifecycle7.getValue();
                                pb pbVar18 = pbVar7;
                                boolean zI16 = i0Var12.i(pbVar18);
                                Object objU53 = i0Var12.U();
                                if (zI16 || objU53 == w0Var3) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$22$1$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$1$1(0, pbVar18, pb.class, "onCartFooterClick", "onCartFooterClick()V", 0);
                                    i0Var12.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1);
                                    objU53 = menuComposeScreenKt$MenuComposeScreen$7$14$22$1$1;
                                }
                                Function0 function216 = (Function0) ((kotlin.reflect.f) objU53);
                                boolean zI17 = i0Var12.i(pbVar18);
                                Object objU54 = i0Var12.U();
                                if (zI17 || objU54 == w0Var3) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$22$2$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$2$1(0, pbVar18, pb.class, "onViewAllCartsClick", "onViewAllCartsClick()V", 0);
                                    i0Var12.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1);
                                    objU54 = menuComposeScreenKt$MenuComposeScreen$7$14$22$2$1;
                                }
                                Function0 function217 = (Function0) ((kotlin.reflect.f) objU54);
                                boolean zI18 = i0Var12.i(pbVar18);
                                Object objU55 = i0Var12.U();
                                if (zI18 || objU55 == w0Var3) {
                                    MenuComposeScreenKt$MenuComposeScreen$7$14$22$3$1 menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1 = new MenuComposeScreenKt$MenuComposeScreen$7$14$22$3$1(0, pbVar18, pb.class, "onCartFooterShown", "onCartFooterShown()V", 0);
                                    i0Var12.t0(menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1);
                                    objU55 = menuComposeScreenKt$MenuComposeScreen$7$14$22$3$1;
                                }
                                Function0 function218 = (Function0) ((kotlin.reflect.f) objU55);
                                boolean z19 = ((d8) y2Var110.getValue()).f34805a;
                                Object objU56 = i0Var12.U();
                                if (objU56 == w0Var3) {
                                    objU56 = new y3(g1Var6, 1);
                                    i0Var12.t0(objU56);
                                }
                                e9.b(k9Var2, function216, function217, function218, function214, z19, androidx.compose.ui.layout.f0.h(androidx.compose.ui.n.b, (Function1) objU56).then(qVarG5), i0Var12, 0);
                                return Unit.f87273a;
                            }
                        }, i0Var3);
                        androidx.compose.runtime.i0 i0Var12 = i0Var3;
                        androidx.compose.animation.o.d(z5, qVarA12, f0VarP8, g0VarS4, null, fVarD4, i0Var12, 200064, 16);
                        i0Var12.u();
                    } else {
                        i0Var4.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 54);
            qVar2 = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new ma(pbVar, aVar, qVar2, z, map, map2, function1, function2, function3, function4, function0, function5, i2);
        }
    }

    public static final vf b(androidx.compose.runtime.y2 y2Var) {
        return (vf) y2Var.getValue();
    }

    public static final boolean c(androidx.compose.runtime.y2 y2Var) {
        return ((Boolean) y2Var.getValue()).booleanValue();
    }

    public static final boolean d(androidx.compose.runtime.y2 y2Var) {
        return ((Boolean) y2Var.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:110:0x020d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0215  */
    /* JADX WARN: Code duplicated, block: B:114:0x0229  */
    /* JADX WARN: Code duplicated, block: B:117:0x0239  */
    /* JADX WARN: Code duplicated, block: B:120:0x0242  */
    /* JADX WARN: Code duplicated, block: B:122:0x0245  */
    /* JADX WARN: Code duplicated, block: B:125:0x024d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0254  */
    /* JADX WARN: Code duplicated, block: B:130:0x0257  */
    /* JADX WARN: Code duplicated, block: B:133:0x0284  */
    /* JADX WARN: Code duplicated, block: B:135:0x028a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0292  */
    /* JADX WARN: Code duplicated, block: B:139:0x0298  */
    /* JADX WARN: Code duplicated, block: B:140:0x029b  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:151:0x02db  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:158:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:162:0x0303  */
    /* JADX WARN: Code duplicated, block: B:163:0x0306  */
    /* JADX WARN: Code duplicated, block: B:166:0x030b  */
    /* JADX WARN: Code duplicated, block: B:167:0x0332  */
    /* JADX WARN: Code duplicated, block: B:169:0x0336  */
    /* JADX WARN: Code duplicated, block: B:173:0x0342  */
    /* JADX WARN: Code duplicated, block: B:174:0x0345  */
    /* JADX WARN: Code duplicated, block: B:177:0x034a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0373 A[PHI: r38
  0x0373: PHI (r38v2 androidx.compose.runtime.y2) = 
  (r38v1 androidx.compose.runtime.y2)
  (r38v1 androidx.compose.runtime.y2)
  (r38v1 androidx.compose.runtime.y2)
  (r38v1 androidx.compose.runtime.y2)
  (r38v1 androidx.compose.runtime.y2)
  (r38v1 androidx.compose.runtime.y2)
  (r38v1 androidx.compose.runtime.y2)
  (r38v1 androidx.compose.runtime.y2)
  (r38v1 androidx.compose.runtime.y2)
  (r38v1 androidx.compose.runtime.y2)
  (r38v5 androidx.compose.runtime.y2)
 binds: [B:168:0x0334, B:170:0x033a, B:175:0x0347, B:430:0x0373, B:157:0x02f7, B:159:0x02fb, B:164:0x0308, B:149:0x02d7, B:136:0x0290, B:141:0x029d, B:115:0x0235] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:180:0x0376  */
    /* JADX WARN: Code duplicated, block: B:190:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:193:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:195:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:197:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:200:0x03db  */
    /* JADX WARN: Code duplicated, block: B:203:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:206:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:208:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:211:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:213:0x0402  */
    /* JADX WARN: Code duplicated, block: B:214:0x0409  */
    /* JADX WARN: Code duplicated, block: B:216:0x040d  */
    /* JADX WARN: Code duplicated, block: B:227:0x042a  */
    /* JADX WARN: Code duplicated, block: B:229:0x042e  */
    /* JADX WARN: Code duplicated, block: B:237:0x044f  */
    /* JADX WARN: Code duplicated, block: B:240:0x045a  */
    /* JADX WARN: Code duplicated, block: B:243:0x0475 A[LOOP:1: B:238:0x0454->B:243:0x0475, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:249:0x04a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:251:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:254:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:257:0x04d0 A[LOOP:0: B:252:0x04ab->B:257:0x04d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:260:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:261:0x04dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x04de  */
    /* JADX WARN: Code duplicated, block: B:263:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:271:0x0524  */
    /* JADX WARN: Code duplicated, block: B:273:0x0534  */
    /* JADX WARN: Code duplicated, block: B:276:0x0541  */
    /* JADX WARN: Code duplicated, block: B:279:0x0550  */
    /* JADX WARN: Code duplicated, block: B:280:0x0552  */
    /* JADX WARN: Code duplicated, block: B:284:0x0564  */
    /* JADX WARN: Code duplicated, block: B:287:0x0577  */
    /* JADX WARN: Code duplicated, block: B:290:0x058a  */
    /* JADX WARN: Code duplicated, block: B:291:0x0594  */
    /* JADX WARN: Code duplicated, block: B:294:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:297:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:300:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:303:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:307:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:311:0x0618  */
    /* JADX WARN: Code duplicated, block: B:317:0x0661  */
    /* JADX WARN: Code duplicated, block: B:320:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:321:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:325:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:330:0x0715  */
    /* JADX WARN: Code duplicated, block: B:331:0x0718  */
    /* JADX WARN: Code duplicated, block: B:337:0x072b  */
    /* JADX WARN: Code duplicated, block: B:343:0x077b  */
    /* JADX WARN: Code duplicated, block: B:349:0x07be  */
    /* JADX WARN: Code duplicated, block: B:355:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:358:0x0801  */
    /* JADX WARN: Code duplicated, block: B:359:0x0804  */
    /* JADX WARN: Code duplicated, block: B:363:0x0812  */
    /* JADX WARN: Code duplicated, block: B:366:0x0823  */
    /* JADX WARN: Code duplicated, block: B:367:0x0826  */
    /* JADX WARN: Code duplicated, block: B:370:0x082f  */
    /* JADX WARN: Code duplicated, block: B:371:0x0832  */
    /* JADX WARN: Code duplicated, block: B:377:0x0840  */
    /* JADX WARN: Code duplicated, block: B:380:0x0851  */
    /* JADX WARN: Code duplicated, block: B:381:0x0854  */
    /* JADX WARN: Code duplicated, block: B:385:0x085d  */
    /* JADX WARN: Code duplicated, block: B:388:0x0885  */
    /* JADX WARN: Code duplicated, block: B:389:0x0888  */
    /* JADX WARN: Code duplicated, block: B:393:0x089a  */
    /* JADX WARN: Code duplicated, block: B:398:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:399:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:402:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:403:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:407:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:411:0x091d  */
    /* JADX WARN: Code duplicated, block: B:413:0x097a  */
    /* JADX WARN: Code duplicated, block: B:416:0x0988  */
    /* JADX WARN: Code duplicated, block: B:418:0x04d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:0x04d7 A[EDGE_INSN: B:419:0x04d7->B:259:0x04d7 BREAK  A[LOOP:0: B:252:0x04ab->B:257:0x04d0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:420:0x0479 A[EDGE_INSN: B:420:0x0479->B:245:0x0479 BREAK  A[LOOP:1: B:238:0x0454->B:243:0x0475], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x0436 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x0431 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x0379 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:? A[LOOP:4: B:152:0x02df->B:432:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:73:0x0105  */
    /* JADX WARN: Code duplicated, block: B:76:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0111  */
    /* JADX WARN: Code duplicated, block: B:78:0x0114  */
    /* JADX WARN: Code duplicated, block: B:81:0x011a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0120  */
    /* JADX WARN: Code duplicated, block: B:85:0x012d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0135  */
    /* JADX WARN: Code duplicated, block: B:91:0x014c  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ca  */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x02a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:166:0x030b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:177:0x034a, please report this as an issue */
    public static final void e(final pb pbVar, final kotlinx.collections.immutable.b bVar, final in.swiggy.android.widget.list.paging.j jVar, final boolean z, final in.swiggy.android.widget.compose.factory.a aVar, final androidx.compose.ui.q qVar, boolean z2, final boolean z3, final boolean z4, final boolean z5, final float f2, int i2, Function1 function1, final Function1 function2, androidx.compose.runtime.m mVar, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        Function1 function3;
        int i8;
        boolean z6;
        final int i9;
        final Function1 function4;
        final boolean z7;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.y1 y1VarW;
        int i10;
        androidx.compose.runtime.w0 w0Var;
        Function1 function5;
        Object objU;
        androidx.compose.runtime.h1 h1Var;
        androidx.compose.runtime.h1 h1VarW;
        kotlinx.collections.immutable.b bVar2;
        androidx.compose.runtime.h1 h1VarW2;
        kotlinx.collections.immutable.b bVar3;
        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle;
        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle2;
        final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle3;
        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle4;
        Object objU2;
        Object objU3;
        androidx.compose.animation.core.b bVar4;
        Object objU4;
        ExecutorService executorService;
        boolean zG;
        ArrayList arrayList;
        int i11;
        androidx.compose.runtime.y2 y2Var;
        int i12;
        in.swiggy.android.widget.compose.kit.c2 c2Var;
        androidx.compose.runtime.y2 y2Var2;
        in.swiggy.android.widget.menu.reorder.compose.a0 a0Var;
        String str;
        String str2;
        vb vbVar;
        in.swiggy.android.widget.grid.compose.i1 i1Var;
        kotlinx.collections.immutable.b bVar5;
        Iterator<E> it;
        in.swiggy.android.widget.grid.compose.c0 c0Var;
        String str3;
        String str4;
        in.swiggy.android.widget.menu.combo.item.compose.kit.e eVar;
        in.swiggy.android.widget.menu.combo.item.compose.kit.d dVar;
        String str5;
        String str6;
        vb vbVar2;
        in.swiggy.android.widget.dish.compose.kit.j0 j0Var;
        String strM;
        String str7;
        String str8;
        Object obj;
        List list;
        boolean zG2;
        ArrayList arrayList2;
        Iterator it2;
        int i13;
        Object next;
        int i14;
        in.swiggy.android.widget.compose.kit.c2 c2Var2;
        Iterator it3;
        in.swiggy.android.widget.grid.compose.c0 c0Var2;
        String str9;
        wf wfVar;
        String str10;
        String str11;
        Object obj2;
        List list2;
        boolean zG3;
        Object objU5;
        Iterator it4;
        int i15;
        int iIntValue;
        final ba baVar;
        boolean zG4;
        Object objU6;
        Iterator it5;
        int i16;
        int size;
        Integer numValueOf;
        Iterator it6;
        final Integer num;
        androidx.compose.runtime.h1 h1VarW3;
        androidx.compose.runtime.h1 h1VarW4;
        View view;
        boolean zG5;
        Object objU7;
        boolean z8;
        float f3;
        Object objU8;
        androidx.compose.runtime.h1 h1Var2;
        Object objU9;
        androidx.compose.runtime.h1 h1Var3;
        Object objU10;
        Object obj3;
        androidx.compose.runtime.h1 h1Var4;
        Object objU11;
        final androidx.compose.runtime.h1 h1Var5;
        Object objU12;
        final androidx.compose.runtime.h1 h1Var6;
        Object objU13;
        final androidx.compose.runtime.h1 h1Var7;
        Object objU14;
        androidx.compose.runtime.h1 h1Var8;
        boolean z9;
        boolean zH;
        Object objU15;
        androidx.compose.runtime.y2 y2Var3;
        boolean zH2;
        Object objU16;
        androidx.compose.runtime.y2 y2Var4;
        boolean zI;
        Object objU17;
        Function1 function6;
        in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar;
        int i17;
        boolean z10;
        boolean zG6;
        Object menuComposeScreenKt$MenuWidgetList$4$1;
        androidx.compose.animation.core.b bVar6;
        char c2;
        androidx.compose.runtime.y2 y2Var5;
        in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar2;
        boolean z11;
        boolean z12;
        Object objU18;
        in.swiggy.android.widget.list.paging.j jVar2;
        kotlinx.collections.immutable.b bVar7;
        pb pbVar2;
        final androidx.compose.runtime.h1 h1Var9;
        boolean z13;
        boolean zG7;
        Object objU19;
        kotlinx.collections.immutable.b bVar8;
        androidx.compose.runtime.h1 h1Var10;
        int i18;
        androidx.compose.runtime.h1 h1VarW5;
        boolean zG8;
        Object objU20;
        androidx.compose.runtime.h1 h1Var11;
        boolean zI2;
        Object objU21;
        kotlin.coroutines.d dVar2;
        boolean z14;
        boolean zI3;
        Object objU22;
        boolean z15;
        boolean z16;
        boolean z17;
        Object objU23;
        Function1 function7;
        boolean z18;
        Object objU24;
        androidx.compose.ui.unit.d dVar3;
        Integer numValueOf2;
        boolean z19;
        boolean zG9;
        Object menuComposeScreenKt$MenuWidgetList$12$1;
        Integer num2;
        boolean z20;
        boolean z21;
        boolean zG10;
        Object objU25;
        boolean zI4;
        Object objU26;
        Object objU27;
        androidx.compose.foundation.lazy.grid.y yVar = jVar.b;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(932989437);
        int i19 = i3 | (i0Var2.i(pbVar) ? 4 : 2) | (i0Var2.g(bVar) ? 32 : 16) | (i0Var2.g(jVar) ? 256 : 128) | (i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(aVar) ? 16384 : 8192);
        if ((i3 & 196608) == 0) {
            i19 |= i0Var2.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i20 = i19 | 1572864 | (i0Var2.h(z3) ? 8388608 : 4194304) | (i0Var2.h(z4) ? 67108864 : 33554432) | (i0Var2.h(z5) ? 536870912 : 268435456);
        int i21 = (i0Var2.d(f2) ? 4 : 2) | i4;
        int i22 = i5 & Barcode.FORMAT_PDF417;
        if (i22 != 0) {
            i7 = i21 | 48;
            i6 = i2;
        } else {
            i6 = i2;
            i7 = i21 | (i0Var2.e(i6) ? 32 : 16);
        }
        int i23 = i5 & 4096;
        if (i23 == 0) {
            if ((i4 & 384) == 0) {
                function3 = function1;
                i7 |= i0Var2.i(function3) ? 256 : 128;
            }
            i8 = i7 | (i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024);
            if ((i20 & 306783379) == 306783378 || (i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (i0Var2.Z(i20 & 1, z6)) {
                if (i22 != 0) {
                    i10 = 0;
                } else {
                    i10 = i6;
                }
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i23 != 0) {
                    objU27 = i0Var2.U();
                    if (objU27 == w0Var) {
                        objU27 = new a8(18);
                        i0Var2.t0(objU27);
                    }
                    function5 = (Function1) objU27;
                } else {
                    function5 = function3;
                }
                objU = i0Var2.U();
                if (objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(null);
                    i0Var2.t0(objU);
                }
                h1Var = (androidx.compose.runtime.h1) objU;
                h1VarW = androidx.compose.runtime.t.w(bVar, i0Var2);
                bVar2 = (kotlinx.collections.immutable.b) h1Var.getValue();
                if (bVar2 == null) {
                    bVar2 = bVar;
                }
                h1VarW2 = androidx.compose.runtime.t.w(bVar2, i0Var2);
                bVar3 = bVar2;
                y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(pbVar.Y1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(pbVar.T1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(pbVar.c0, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(pbVar.o2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                y2VarCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(pbVar.x1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                    i0Var2.t0(objU2);
                }
                final in.swiggy.android.widget.compose.kit.k0 k0Var = (in.swiggy.android.widget.compose.kit.k0) objU2;
                objU3 = i0Var2.U();
                if (objU3 == w0Var) {
                    objU3 = androidx.compose.animation.core.c.a(1.0f);
                    i0Var2.t0(objU3);
                }
                bVar4 = (androidx.compose.animation.core.b) objU3;
                objU4 = i0Var2.U();
                if (objU4 == w0Var) {
                    objU4 = Executors.newSingleThreadExecutor();
                    i0Var2.t0(objU4);
                }
                executorService = (ExecutorService) objU4;
                zG = i0Var2.g(bVar3);
                Object objU28 = i0Var2.U();
                if (!zG || objU28 == w0Var) {
                    bVar3.getClass();
                    arrayList = new ArrayList();
                    i11 = 0;
                    for (Object obj4 : bVar3) {
                        i12 = i11 + 1;
                        if (i11 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        c2Var = (in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) obj4).f69889a.getValue();
                        if (c2Var instanceof in.swiggy.android.widget.dish.compose.kit.k0) {
                            in.swiggy.android.widget.dish.compose.kit.k0 k0Var2 = (in.swiggy.android.widget.dish.compose.kit.k0) c2Var;
                            j0Var = k0Var2.f70920f;
                            strM = k0Var2.f70917c;
                            y2Var2 = y2VarCollectAsStateWithLifecycle4;
                            if (j0Var.f70906d != MenuCategoryHeaderKind.CATEGORY) {
                                vbVar2 = null;
                            } else {
                                str7 = j0Var.x;
                                if (StringsKt.T(str7)) {
                                    str7 = null;
                                }
                                if (str7 == null) {
                                    str7 = j0Var.f70904a;
                                }
                                String str12 = str7;
                                str8 = j0Var.z;
                                if (str8 != null) {
                                    if (StringsKt.T(str8)) {
                                        str8 = null;
                                    }
                                    if (str8 != null) {
                                        strM = defpackage.w.m(strM, "_", str8);
                                    }
                                }
                                vbVar = new vb(i11 + "_" + strM, str12, j0Var.y, i11, j0Var.A, false, 32);
                                vbVar2 = vbVar;
                            }
                        } else {
                            y2Var2 = y2VarCollectAsStateWithLifecycle4;
                            if (c2Var instanceof in.swiggy.android.widget.menu.combo.item.compose.kit.e) {
                                eVar = (in.swiggy.android.widget.menu.combo.item.compose.kit.e) c2Var;
                                dVar = eVar.f75003f;
                                str5 = dVar.f74992f;
                                if (str5 != null) {
                                    if (StringsKt.T(str5)) {
                                        str6 = null;
                                    } else {
                                        str6 = str5;
                                    }
                                    if (str6 != null) {
                                        vbVar = new vb(i11 + "_" + eVar.f75000c, str6, dVar.f74991e, i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar.f74989c, 16);
                                        vbVar2 = vbVar;
                                    }
                                }
                                vbVar2 = null;
                            } else if (c2Var instanceof in.swiggy.android.widget.grid.compose.i1) {
                                i1Var = (in.swiggy.android.widget.grid.compose.i1) c2Var;
                                bVar5 = i1Var.f71620d;
                                if (bVar5 != null || !bVar5.isEmpty()) {
                                    it = bVar5.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.grid.dish.first.compose.kit.r) {
                                                c0Var = i1Var.I;
                                                if (c0Var != null && (str3 = c0Var.b) != null) {
                                                    if (StringsKt.T(str3)) {
                                                        str4 = null;
                                                    } else {
                                                        str4 = str3;
                                                    }
                                                    if (str4 != null) {
                                                        vbVar = new vb(i11 + "_" + i1Var.f71619c, str4, bVar5.size(), i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
                                                        vbVar2 = vbVar;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                vbVar2 = null;
                            } else {
                                if ((c2Var instanceof in.swiggy.android.widget.menu.reorder.compose.a0) && (str = (a0Var = (in.swiggy.android.widget.menu.reorder.compose.a0) c2Var).f75714d) != null) {
                                    if (StringsKt.T(str)) {
                                        str2 = null;
                                    } else {
                                        str2 = str;
                                    }
                                    if (str2 != null) {
                                        vbVar = new vb(i11 + "_" + a0Var.f75713c, str2, a0Var.f75716f.size(), i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
                                        vbVar2 = vbVar;
                                    }
                                }
                                vbVar2 = null;
                            }
                        }
                        if (vbVar2 != null) {
                            arrayList.add(vbVar2);
                        }
                        i11 = i12;
                        y2VarCollectAsStateWithLifecycle4 = y2Var2;
                    }
                    y2Var = y2VarCollectAsStateWithLifecycle4;
                    i0Var2.t0(arrayList);
                    obj = arrayList;
                } else {
                    y2Var = y2VarCollectAsStateWithLifecycle4;
                    obj = objU28;
                }
                list = (List) obj;
                zG2 = i0Var2.g(bVar3);
                Object objU29 = i0Var2.U();
                if (!zG2 || objU29 == w0Var) {
                    bVar3.getClass();
                    arrayList2 = new ArrayList();
                    i13 = 0;
                    for (it2 = bVar3.iterator(); it2.hasNext(); it2 = it3) {
                        next = it2.next();
                        i14 = i13 + 1;
                        if (i13 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        c2Var2 = (in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) next).f69889a.getValue();
                        if (c2Var2 instanceof in.swiggy.android.widget.dish.compose.kit.k0) {
                            in.swiggy.android.widget.dish.compose.kit.j0 j0Var2 = ((in.swiggy.android.widget.dish.compose.kit.k0) c2Var2).f70920f;
                            str11 = j0Var2.f70904a;
                            if (StringsKt.T(str11)) {
                                str11 = null;
                            }
                            it3 = it2;
                            wfVar = str11 != null ? new wf(str11, j0Var2.A, i13) : null;
                            if (wfVar != null) {
                                arrayList2.add(wfVar);
                            }
                            i13 = i14;
                        } else {
                            it3 = it2;
                            if (c2Var2 instanceof in.swiggy.android.widget.menu.combo.item.compose.kit.e) {
                                str10 = ((in.swiggy.android.widget.menu.combo.item.compose.kit.e) c2Var2).f75003f.f74988a;
                                if (StringsKt.T(str10)) {
                                    str10 = null;
                                }
                                if (str10 != null) {
                                    wfVar = new wf(str10, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i13);
                                }
                            } else if (!(c2Var2 instanceof in.swiggy.android.widget.grid.compose.i1) && (c0Var2 = ((in.swiggy.android.widget.grid.compose.i1) c2Var2).I) != null && (str9 = c0Var2.b) != null) {
                                if (StringsKt.T(str9)) {
                                    str9 = null;
                                }
                                wfVar = str9 != null ? new wf(str9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i13) : null;
                            }
                            if (wfVar != null) {
                                arrayList2.add(wfVar);
                            }
                            i13 = i14;
                        }
                        if (wfVar != null) {
                            arrayList2.add(wfVar);
                        }
                        i13 = i14;
                    }
                    i0Var2.t0(arrayList2);
                    obj2 = arrayList2;
                } else {
                    obj2 = objU29;
                }
                list2 = (List) obj2;
                zG3 = i0Var2.g(bVar3);
                objU5 = i0Var2.U();
                if (zG3 || objU5 == w0Var) {
                    it4 = bVar3.iterator();
                    i15 = 0;
                    while (true) {
                        if (!it4.hasNext()) {
                            i15 = -1;
                            break;
                        } else if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it4.next()).f69889a.getValue()).i(), "MenuFilterBadgeUiItem")) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                    objU5 = Integer.valueOf(i15);
                    i0Var2.t0(objU5);
                }
                iIntValue = ((Number) objU5).intValue();
                baVar = (ba) ((androidx.compose.runtime.w2) pbVar.d2).getValue();
                zG4 = i0Var2.g(bVar3) | i0Var2.g(baVar);
                objU6 = i0Var2.U();
                if (zG4 || objU6 == w0Var) {
                    if (baVar == null) {
                        numValueOf = null;
                    } else {
                        it5 = bVar3.iterator();
                        i16 = 0;
                        while (true) {
                            if (!it5.hasNext()) {
                                i16 = -1;
                                break;
                            }
                            it6 = it5;
                            if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it5.next()).f69889a.getValue()).i(), "MenuFreebieUiItem")) {
                                break;
                            }
                            i16++;
                            it5 = it6;
                        }
                        if (i16 >= 0) {
                            size = i16 + 1;
                        } else if (iIntValue >= 0) {
                            size = iIntValue + 1;
                        } else {
                            size = bVar3.size();
                        }
                        numValueOf = Integer.valueOf(size);
                    }
                    i0Var2.t0(numValueOf);
                    objU6 = numValueOf;
                }
                num = (Integer) objU6;
                h1VarW3 = androidx.compose.runtime.t.w(num, i0Var2);
                h1VarW4 = androidx.compose.runtime.t.w(Integer.valueOf(i10), i0Var2);
                view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                zG5 = i0Var2.g((yb) y2Var.getValue());
                objU7 = i0Var2.U();
                if (zG5 || objU7 == w0Var) {
                    if (!((yb) y2Var.getValue()).f35945a || ((yb) y2Var.getValue()).b) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (((yb) y2Var.getValue()).b) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        f3 = 16.0f;
                    }
                    objU7 = new in.swiggy.android.widget.menu.filter.badge.compose.q(f3, z8);
                    i0Var2.t0(objU7);
                }
                final in.swiggy.android.widget.menu.filter.badge.compose.q qVar2 = (in.swiggy.android.widget.menu.filter.badge.compose.q) objU7;
                objU8 = i0Var2.U();
                if (objU8 == w0Var) {
                    objU8 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var2.t0(objU8);
                }
                h1Var2 = (androidx.compose.runtime.h1) objU8;
                objU9 = i0Var2.U();
                if (objU9 == w0Var) {
                    objU9 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var2.t0(objU9);
                }
                h1Var3 = (androidx.compose.runtime.h1) objU9;
                objU10 = i0Var2.U();
                if (objU10 == w0Var) {
                    obj3 = null;
                    objU10 = androidx.compose.runtime.t.p(null);
                    i0Var2.t0(objU10);
                } else {
                    obj3 = null;
                }
                h1Var4 = (androidx.compose.runtime.h1) objU10;
                objU11 = i0Var2.U();
                if (objU11 == w0Var) {
                    objU11 = androidx.compose.runtime.t.p(obj3);
                    i0Var2.t0(objU11);
                }
                h1Var5 = (androidx.compose.runtime.h1) objU11;
                objU12 = i0Var2.U();
                if (objU12 == w0Var) {
                    objU12 = androidx.compose.runtime.t.p(obj3);
                    i0Var2.t0(objU12);
                }
                h1Var6 = (androidx.compose.runtime.h1) objU12;
                objU13 = i0Var2.U();
                if (objU13 == w0Var) {
                    objU13 = androidx.compose.runtime.t.p(obj3);
                    i0Var2.t0(objU13);
                }
                h1Var7 = (androidx.compose.runtime.h1) objU13;
                objU14 = i0Var2.U();
                if (objU14 == w0Var) {
                    objU14 = androidx.compose.runtime.t.p(obj3);
                    i0Var2.t0(objU14);
                }
                h1Var8 = (androidx.compose.runtime.h1) objU14;
                z9 = ((ld) y2VarCollectAsStateWithLifecycle3.getValue()).f35214a;
                zH = i0Var2.h(z9) | i0Var2.e(iIntValue) | i0Var2.g(num);
                objU15 = i0Var2.U();
                if (zH || objU15 == w0Var) {
                    objU15 = androidx.compose.runtime.t.h(new pa(z9, iIntValue, jVar, num));
                    i0Var2.t0(objU15);
                }
                y2Var3 = (androidx.compose.runtime.y2) objU15;
                zH2 = i0Var2.h(z9);
                objU16 = i0Var2.U();
                if (zH2 || objU16 == w0Var) {
                    objU16 = androidx.compose.runtime.t.h(new qa(z9, h1Var6, h1Var7, h1Var5, 0));
                    i0Var2.t0(objU16);
                }
                y2Var4 = (androidx.compose.runtime.y2) objU16;
                zI = i0Var2.i(pbVar) | i0Var2.g(h1VarW) | i0Var2.i(bVar4);
                objU17 = i0Var2.U();
                if (!zI || objU17 == w0Var) {
                    function6 = function5;
                    MenuComposeScreenKt$MenuWidgetList$3$1 menuComposeScreenKt$MenuWidgetList$3$1 = new MenuComposeScreenKt$MenuWidgetList$3$1(pbVar, bVar4, h1VarW, h1Var, null);
                    i0Var2.t0(menuComposeScreenKt$MenuWidgetList$3$1);
                    objU17 = menuComposeScreenKt$MenuWidgetList$3$1;
                } else {
                    function6 = function5;
                }
                androidx.compose.runtime.j.i(pbVar, bVar4, (Function2) objU17, i0Var2);
                fVar = (in.swiggy.android.widget.menu.cross.sell.compose.factory.f) y2VarCollectAsStateWithLifecycle.getValue();
                boolean zG11 = i0Var2.g(y2VarCollectAsStateWithLifecycle) | i0Var2.i(r30) | i0Var2.i(pbVar) | i0Var2.g(h1VarW2) | i0Var2.g(r27);
                i17 = i20 & 896;
                if (i17 == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zG6 = zG11 | z10 | i0Var2.g(h1VarW4);
                Object objU30 = i0Var2.U();
                if (!zG6 || objU30 == w0Var) {
                    bVar6 = bVar4;
                    c2 = 256;
                    y2Var5 = y2VarCollectAsStateWithLifecycle;
                    fVar2 = fVar;
                    menuComposeScreenKt$MenuWidgetList$4$1 = new MenuComposeScreenKt$MenuWidgetList$4$1(pbVar, h1VarW2, h1VarW3, jVar, h1VarW4, y2Var5, view, null);
                    i0Var2.t0(menuComposeScreenKt$MenuWidgetList$4$1);
                } else {
                    fVar2 = fVar;
                    bVar6 = bVar4;
                    menuComposeScreenKt$MenuWidgetList$4$1 = objU30;
                    c2 = 256;
                    y2Var5 = y2VarCollectAsStateWithLifecycle;
                }
                androidx.compose.runtime.j.g(i0Var2, fVar2, (Function2) menuComposeScreenKt$MenuWidgetList$4$1);
                kd kdVar = (kd) y2VarCollectAsStateWithLifecycle2.getValue();
                boolean zG12 = i0Var2.g(y2VarCollectAsStateWithLifecycle2) | i0Var2.g(r5) | i0Var2.i(pbVar) | i0Var2.g(y2Var5);
                if (i17 == c2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zG12 | z11;
                objU18 = i0Var2.U();
                if (!z12 || objU18 == w0Var) {
                    jVar2 = jVar;
                    bVar7 = r5;
                    MenuComposeScreenKt$MenuWidgetList$5$1 menuComposeScreenKt$MenuWidgetList$5$1 = new MenuComposeScreenKt$MenuWidgetList$5$1(bVar7, pbVar, jVar2, y2VarCollectAsStateWithLifecycle2, h1Var8, y2Var5, null);
                    pbVar2 = pbVar;
                    h1Var9 = h1Var8;
                    z13 = false;
                    i0Var2.t0(menuComposeScreenKt$MenuWidgetList$5$1);
                    objU18 = menuComposeScreenKt$MenuWidgetList$5$1;
                } else {
                    jVar2 = jVar;
                    pbVar2 = pbVar;
                    bVar7 = bVar3;
                    h1Var9 = h1Var8;
                    z13 = false;
                }
                androidx.compose.runtime.j.i(kdVar, bVar7, (Function2) objU18, i0Var2);
                Boolean boolValueOf = Boolean.valueOf(bVar7.isEmpty());
                Integer numValueOf3 = Integer.valueOf(iIntValue);
                Boolean boolValueOf2 = Boolean.valueOf(((ld) y2VarCollectAsStateWithLifecycle3.getValue()).f35214a);
                zG7 = i0Var2.g(bVar7) | i0Var2.g(y2VarCollectAsStateWithLifecycle3) | i0Var2.e(iIntValue);
                objU19 = i0Var2.U();
                if (!zG7 || objU19 == w0Var) {
                    bVar8 = bVar7;
                    h1Var10 = h1Var2;
                    objU19 = new MenuComposeScreenKt$MenuWidgetList$6$1(bVar8, iIntValue, y2VarCollectAsStateWithLifecycle3, h1Var10, h1Var6, h1Var7, h1Var3, null);
                    i18 = iIntValue;
                    i0Var2.t0(objU19);
                } else {
                    bVar8 = bVar7;
                    i18 = iIntValue;
                    h1Var10 = h1Var2;
                }
                androidx.compose.runtime.j.h(boolValueOf, numValueOf3, boolValueOf2, (Function2) objU19, i0Var2);
                Function1 function8 = function6;
                h1VarW5 = androidx.compose.runtime.t.w(function8, i0Var2);
                zG8 = i0Var2.g(y2Var3) | i0Var2.g(y2Var4) | i0Var2.g(h1VarW5);
                objU20 = i0Var2.U();
                if (!zG8 || objU20 == w0Var) {
                    androidx.compose.runtime.h1 h1Var12 = h1Var10;
                    objU20 = new MenuComposeScreenKt$MenuWidgetList$7$1(y2Var3, y2Var4, h1Var12, h1Var3, h1Var4, h1VarW5, null);
                    h1Var11 = h1Var12;
                    i0Var2.t0(objU20);
                } else {
                    h1Var11 = h1Var10;
                }
                androidx.compose.runtime.j.i(y2Var3, y2Var4, (Function2) objU20, i0Var2);
                zI2 = i0Var2.i(pbVar2) | i0Var2.i(list);
                objU21 = i0Var2.U();
                if (!zI2 || objU21 == w0Var) {
                    dVar2 = null;
                    objU21 = new MenuComposeScreenKt$MenuWidgetList$8$1(pbVar2, list, null);
                    i0Var2.t0(objU21);
                } else {
                    dVar2 = null;
                }
                androidx.compose.runtime.j.g(i0Var2, list, (Function2) objU21);
                if (i17 == c2) {
                    z14 = true;
                } else {
                    z14 = z13;
                }
                zI3 = z14 | i0Var2.i(pbVar2);
                objU22 = i0Var2.U();
                if (zI3 || objU22 == w0Var) {
                    objU22 = new MenuComposeScreenKt$MenuWidgetList$9$1(jVar2, pbVar2, dVar2);
                    i0Var2.t0(objU22);
                }
                androidx.compose.runtime.j.i(yVar, pbVar2, (Function2) objU22, i0Var2);
                if (i17 == c2) {
                    z15 = true;
                } else {
                    z15 = z13;
                }
                if ((i8 & 7168) == 2048) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = z15 | z16;
                objU23 = i0Var2.U();
                if (!z17 || objU23 == w0Var) {
                    function7 = function2;
                    objU23 = new MenuComposeScreenKt$MenuWidgetList$10$1(function7, jVar2, dVar2);
                    i0Var2.t0(objU23);
                } else {
                    function7 = function2;
                }
                androidx.compose.runtime.j.i(yVar, function7, (Function2) objU23, i0Var2);
                if (i17 == c2) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                objU24 = i0Var2.U();
                if (z18 || objU24 == w0Var) {
                    objU24 = new MenuComposeScreenKt$MenuWidgetList$11$1(jVar2, h1Var11, dVar2);
                    i0Var2.t0(objU24);
                }
                androidx.compose.runtime.j.g(i0Var2, yVar, (Function2) objU24);
                dVar3 = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
                numValueOf2 = Integer.valueOf(i18);
                Float fValueOf = Float.valueOf(dVar3.l0());
                boolean zE = i0Var2.e(i18);
                if (i17 == c2) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                zG9 = zE | z19 | i0Var2.g(dVar3);
                Object objU31 = i0Var2.U();
                if (!zG9 || objU31 == w0Var) {
                    num2 = numValueOf2;
                    menuComposeScreenKt$MenuWidgetList$12$1 = new MenuComposeScreenKt$MenuWidgetList$12$1(i18, h1Var3, jVar2, dVar3, null);
                    i0Var2.t0(menuComposeScreenKt$MenuWidgetList$12$1);
                } else {
                    num2 = numValueOf2;
                    menuComposeScreenKt$MenuWidgetList$12$1 = objU31;
                }
                androidx.compose.runtime.j.h(yVar, num2, fValueOf, (Function2) menuComposeScreenKt$MenuWidgetList$12$1, i0Var2);
                Object[] objArr = {yVar, list2, Integer.valueOf(i10), Float.valueOf(dVar3.l0())};
                if (i17 == 256) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean zI5 = z20 | i0Var2.i(list2);
                if ((i8 & 112) == 32) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                zG10 = zI5 | z21 | i0Var2.g(dVar3) | i0Var2.i(pbVar2);
                objU25 = i0Var2.U();
                if (zG10 || objU25 == w0Var) {
                    MenuComposeScreenKt$MenuWidgetList$13$1 menuComposeScreenKt$MenuWidgetList$13$1 = new MenuComposeScreenKt$MenuWidgetList$13$1(jVar, list2, i10, dVar3, pbVar2, h1Var4, null);
                    i0Var2.t0(menuComposeScreenKt$MenuWidgetList$13$1);
                    objU25 = menuComposeScreenKt$MenuWidgetList$13$1;
                }
                androidx.compose.runtime.j.j(objArr, (Function2) objU25, i0Var2);
                zI4 = i0Var2.i(executorService);
                objU26 = i0Var2.U();
                if (zI4 || objU26 == w0Var) {
                    objU26 = new ra(executorService, 0);
                    i0Var2.t0(objU26);
                }
                androidx.compose.runtime.j.e(executorService, (Function1) objU26, i0Var2);
                final androidx.compose.animation.core.b bVar9 = bVar6;
                final kotlinx.collections.immutable.b bVar10 = bVar8;
                final int i24 = i18;
                androidx.compose.runtime.i0 i0Var3 = i0Var2;
                androidx.compose.runtime.j.a(androidx.compose.foundation.text.s.f5033a.a(executorService), androidx.compose.runtime.internal.g.d(83398333, new Function2() { // from class: in.swiggy.android.compose.screen.host.sa
                    /* JADX WARN: Code duplicated, block: B:102:0x038c  */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj5, Object obj6) {
                        long jA;
                        pb pbVar3;
                        final kotlinx.collections.immutable.b bVar11;
                        androidx.compose.foundation.layout.k0 k0Var3;
                        boolean z22;
                        boolean z23;
                        ub ubVar;
                        pb pbVar4;
                        boolean z24;
                        Object obj7;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj5;
                        int iIntValue2 = ((Integer) obj6).intValue();
                        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                            in.swiggy.android.widget.list.paging.j jVar3 = jVar;
                            boolean zG13 = i0Var4.g(jVar3);
                            Object objU32 = i0Var4.U();
                            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                            if (zG13 || objU32 == w0Var2) {
                                objU32 = new w3(jVar3, 1);
                                i0Var4.t0(objU32);
                            }
                            androidx.compose.material.pullrefresh.g gVarT = in.swiggy.android.commons.utils.c.T(false, (Function0) objU32, i0Var4, 6);
                            final pb pbVar5 = pbVar;
                            boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.w2) pbVar5.Z1).getValue()).booleanValue();
                            ga gaVar = (ga) ((androidx.compose.runtime.w2) pbVar5.b2).getValue();
                            fa faVar = (fa) ((androidx.compose.runtime.w2) pbVar5.c2).getValue();
                            boolean z25 = z;
                            kotlinx.collections.immutable.b bVar12 = bVar10;
                            boolean z26 = z25 || (zBooleanValue && bVar12.isEmpty());
                            androidx.compose.foundation.layout.k0 k0Var4 = androidx.compose.foundation.layout.n2.f3607c;
                            androidx.compose.ui.q qVarThen = qVar.then(k0Var4);
                            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                            boolean z27 = z4;
                            androidx.compose.ui.q qVarThen2 = qVarThen.then((!z27 || z26) ? nVar : androidx.compose.material.pullrefresh.e.a(nVar, gVarT, true));
                            final boolean z28 = z3;
                            if (z28) {
                                i0Var4.j0(2029762308);
                                i0Var4.s(false);
                                jA = androidx.compose.ui.graphics.a0.f7014j;
                            } else {
                                i0Var4.j0(2029833329);
                                i0Var4.j0(468356887);
                                jA = com.airbnb.lottie.compose.a.a(i0Var4, false, (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                            }
                            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarThen2, jA, androidx.compose.ui.graphics.i0.b);
                            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                            int iHashCode = Long.hashCode(i0Var4.T);
                            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarD);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function0 = androidx.compose.ui.node.f.b;
                            i0Var4.n0();
                            if (i0Var4.S) {
                                i0Var4.l(function0);
                            } else {
                                i0Var4.w0();
                            }
                            Function2 function9 = androidx.compose.ui.node.f.f7797g;
                            androidx.compose.runtime.j.r(i0Var4, z0VarD, function9);
                            Function2 function10 = androidx.compose.ui.node.f.f7796f;
                            androidx.compose.runtime.j.r(i0Var4, kVarM, function10);
                            Integer numValueOf4 = Integer.valueOf(iHashCode);
                            Function2 function11 = androidx.compose.ui.node.f.f7800j;
                            androidx.compose.runtime.j.r(i0Var4, numValueOf4, function11);
                            Function1 function12 = androidx.compose.ui.node.f.f7801k;
                            androidx.compose.runtime.j.q(i0Var4, function12);
                            androidx.compose.ui.n nVar2 = nVar;
                            Function2 function13 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var4, qVarD2, function13);
                            if (bVar12.isEmpty() || z25) {
                                pbVar3 = pbVar5;
                                bVar11 = bVar12;
                                k0Var3 = k0Var4;
                                nVar2 = nVar2;
                                z22 = false;
                                i0Var4.j0(1713954751);
                            } else {
                                i0Var4.j0(1780931863);
                                androidx.compose.ui.q qVarL = in.swiggy.android.widget.compose.kit.e.l(k0Var4);
                                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                                int iHashCode2 = Long.hashCode(i0Var4.T);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarL);
                                i0Var4.n0();
                                if (i0Var4.S) {
                                    i0Var4.l(function0);
                                } else {
                                    i0Var4.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var4, z0VarD2, function9);
                                androidx.compose.runtime.j.r(i0Var4, kVarM2, function10);
                                androidx.activity.a.u(iHashCode2, i0Var4, function11, i0Var4, function12);
                                androidx.compose.runtime.j.r(i0Var4, qVarD3, function13);
                                androidx.compose.foundation.e eVarA = androidx.compose.foundation.w1.a(i0Var4);
                                Object objU33 = i0Var4.U();
                                if (objU33 == w0Var2) {
                                    objU33 = new t6(5, h1Var5);
                                    i0Var4.t0(objU33);
                                }
                                androidx.compose.ui.q qVarB = androidx.compose.ui.layout.j1.b(k0Var4, (Function1) objU33);
                                androidx.compose.foundation.lazy.grid.a aVar2 = new androidx.compose.foundation.lazy.grid.a(1);
                                androidx.compose.foundation.lazy.grid.y yVar2 = jVar3.b;
                                androidx.compose.foundation.layout.c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7);
                                androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, new androidx.appcompat.app.c0(false));
                                if (!z5) {
                                    eVarA = null;
                                }
                                boolean zG14 = i0Var4.g(bVar12);
                                final Integer num3 = num;
                                boolean zG15 = zG14 | i0Var4.g(num3);
                                final ba baVar2 = baVar;
                                boolean zI6 = zG15 | i0Var4.i(baVar2) | i0Var4.i(pbVar5) | i0Var4.h(z28);
                                final int i25 = i24;
                                boolean zE2 = zI6 | i0Var4.e(i25);
                                final androidx.compose.animation.core.b bVar13 = bVar9;
                                boolean zI7 = zE2 | i0Var4.i(bVar13) | i0Var4.h(true);
                                final androidx.compose.runtime.y2 y2Var6 = y2VarCollectAsStateWithLifecycle3;
                                boolean zG16 = zI7 | i0Var4.g(y2Var6);
                                final androidx.compose.runtime.y2 y2Var7 = y2VarCollectAsStateWithLifecycle5;
                                boolean zG17 = zG16 | i0Var4.g(y2Var7);
                                final in.swiggy.android.widget.menu.filter.badge.compose.q qVar3 = qVar2;
                                boolean zG18 = zG17 | i0Var4.g(qVar3);
                                final in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                                boolean zI8 = zG18 | i0Var4.i(aVar3);
                                Object objU34 = i0Var4.U();
                                if (zI8 || objU34 == w0Var2) {
                                    final androidx.compose.runtime.h1 h1Var13 = h1Var6;
                                    final androidx.compose.runtime.h1 h1Var14 = h1Var7;
                                    final androidx.compose.runtime.h1 h1Var15 = h1Var9;
                                    final in.swiggy.android.widget.compose.kit.k0 k0Var5 = k0Var;
                                    bVar11 = bVar12;
                                    obj7 = new Function1() { // from class: in.swiggy.android.compose.screen.host.va
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj8) {
                                            androidx.compose.foundation.lazy.grid.h hVar2 = (androidx.compose.foundation.lazy.grid.h) obj8;
                                            hVar2.getClass();
                                            final kotlinx.collections.immutable.b bVar14 = bVar11;
                                            int size2 = bVar14.size();
                                            final int i26 = 0;
                                            final Integer num4 = num3;
                                            final int i27 = 1;
                                            int i28 = size2 + (num4 != null ? 1 : 0);
                                            Function1 function14 = new Function1() { // from class: in.swiggy.android.compose.screen.host.wa
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj9) {
                                                    Object objI;
                                                    int i29 = i26;
                                                    kotlinx.collections.immutable.b bVar15 = bVar14;
                                                    Integer num5 = num4;
                                                    int iIntValue3 = ((Integer) obj9).intValue();
                                                    switch (i29) {
                                                        case 0:
                                                            Integer numX = kc.x(iIntValue3, num5);
                                                            return numX != null ? kc.q((in.swiggy.android.widget.compose.kit.h0) bVar15.get(numX.intValue())) : "menu_empty_filter";
                                                        default:
                                                            Integer numX2 = kc.x(iIntValue3, num5);
                                                            return (numX2 == null || (objI = ((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) bVar15.get(numX2.intValue())).f69889a.getValue()).i()) == null) ? "menu_empty_filter" : objI;
                                                    }
                                                }
                                            };
                                            Function1 function15 = new Function1() { // from class: in.swiggy.android.compose.screen.host.wa
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj9) {
                                                    Object objI;
                                                    int i29 = i27;
                                                    kotlinx.collections.immutable.b bVar15 = bVar14;
                                                    Integer num5 = num4;
                                                    int iIntValue3 = ((Integer) obj9).intValue();
                                                    switch (i29) {
                                                        case 0:
                                                            Integer numX = kc.x(iIntValue3, num5);
                                                            return numX != null ? kc.q((in.swiggy.android.widget.compose.kit.h0) bVar15.get(numX.intValue())) : "menu_empty_filter";
                                                        default:
                                                            Integer numX2 = kc.x(iIntValue3, num5);
                                                            return (numX2 == null || (objI = ((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) bVar15.get(numX2.intValue())).f69889a.getValue()).i()) == null) ? "menu_empty_filter" : objI;
                                                    }
                                                }
                                            };
                                            final int i29 = i25;
                                            final androidx.compose.animation.core.b bVar15 = bVar13;
                                            final androidx.compose.runtime.h1 h1Var16 = h1Var13;
                                            final androidx.compose.runtime.h1 h1Var17 = h1Var14;
                                            final androidx.compose.runtime.h1 h1Var18 = h1Var15;
                                            final androidx.compose.runtime.y2 y2Var8 = y2Var6;
                                            final androidx.compose.runtime.y2 y2Var9 = y2Var7;
                                            final ba baVar3 = baVar2;
                                            final pb pbVar6 = pbVar5;
                                            final in.swiggy.android.widget.compose.factory.a aVar4 = aVar3;
                                            final in.swiggy.android.widget.compose.kit.k0 k0Var6 = k0Var5;
                                            final in.swiggy.android.widget.menu.filter.badge.compose.q qVar4 = qVar3;
                                            final boolean z29 = z28;
                                            hVar2.n(i28, function14, null, function15, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.d() { // from class: in.swiggy.android.compose.screen.host.xa
                                                @Override // kotlin.jvm.functions.d
                                                public final Object invoke(Object obj9, Object obj10, Object obj11, Object obj12) {
                                                    int i30;
                                                    androidx.compose.ui.q qVarB2;
                                                    int i31;
                                                    androidx.compose.ui.q qVarD4;
                                                    in.swiggy.android.widget.compose.kit.v vVar;
                                                    androidx.compose.animation.core.w1 w1VarI;
                                                    androidx.compose.ui.q qVarH;
                                                    boolean z30;
                                                    in.swiggy.android.widget.menu.empty.filter.compose.f eVar2;
                                                    androidx.compose.ui.q qVarD5;
                                                    androidx.compose.foundation.lazy.grid.j jVar4 = (androidx.compose.foundation.lazy.grid.j) obj9;
                                                    int iIntValue3 = ((Integer) obj10).intValue();
                                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj11;
                                                    int iIntValue4 = ((Integer) obj12).intValue();
                                                    jVar4.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        i30 = (((androidx.compose.runtime.i0) mVar3).g(jVar4) ? 4 : 2) | iIntValue4;
                                                    } else {
                                                        i30 = iIntValue4;
                                                    }
                                                    if ((iIntValue4 & 48) == 0) {
                                                        i30 |= ((androidx.compose.runtime.i0) mVar3).e(iIntValue3) ? 32 : 16;
                                                    }
                                                    androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar3;
                                                    if (i0Var5.Z(i30 & 1, (i30 & 147) != 146)) {
                                                        Integer numX = kc.x(iIntValue3, num4);
                                                        androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
                                                        androidx.compose.ui.q qVarB3 = androidx.compose.ui.n.b;
                                                        boolean z31 = z29;
                                                        int i32 = i29;
                                                        androidx.compose.animation.core.b bVar16 = bVar15;
                                                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                                        if (numX == null) {
                                                            i0Var5.j0(-1031027487);
                                                            ba baVar4 = baVar3;
                                                            if (baVar4 == null) {
                                                                i0Var5.s(false);
                                                                return Unit.f87273a;
                                                            }
                                                            ArrayList arrayList3 = baVar4.f34687a;
                                                            if (arrayList3.size() > 1) {
                                                                eVar2 = in.swiggy.android.widget.menu.empty.filter.compose.c.f75160a;
                                                            } else {
                                                                eVar2 = (!baVar4.b && arrayList3.size() == 1) ? new in.swiggy.android.widget.menu.empty.filter.compose.e((String) CollectionsKt.U(arrayList3)) : in.swiggy.android.widget.menu.empty.filter.compose.d.f75161a;
                                                            }
                                                            pb pbVar7 = pbVar6;
                                                            boolean zI9 = i0Var5.i(pbVar7);
                                                            Object objU35 = i0Var5.U();
                                                            if (zI9 || objU35 == w0Var3) {
                                                                objU35 = new la(pbVar7, 6);
                                                                i0Var5.t0(objU35);
                                                            }
                                                            Function0 function16 = (Function0) objU35;
                                                            if (z31) {
                                                                i0Var5.j0(-1030627928);
                                                                i0Var5.j0(468356887);
                                                                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                                                                i0Var5.s(false);
                                                                qVarD5 = androidx.compose.foundation.p.d(qVarB3, wVar.Q1(), u0Var);
                                                                i0Var5.s(false);
                                                            } else {
                                                                i0Var5.j0(-1030479655);
                                                                i0Var5.s(false);
                                                                qVarD5 = qVarB3;
                                                            }
                                                            if (i32 >= 0) {
                                                                i0Var5.j0(-1030232089);
                                                                boolean zI10 = i0Var5.i(bVar16);
                                                                Object objU36 = i0Var5.U();
                                                                if (zI10 || objU36 == w0Var3) {
                                                                    objU36 = new r8(bVar16, 7);
                                                                    i0Var5.t0(objU36);
                                                                }
                                                                qVarB3 = androidx.compose.ui.graphics.i0.h(qVarB3, (Function1) objU36);
                                                                i0Var5.s(false);
                                                            } else {
                                                                i0Var5.j0(-1030082855);
                                                                i0Var5.s(false);
                                                            }
                                                            com.google.common.util.concurrent.c.e(eVar2, function16, androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.lazy.grid.j.a(qVarD5.then(qVarB3), androidx.compose.animation.core.c.i(150, 0, null, 6), androidx.compose.animation.core.c.i(150, 0, null, 6), androidx.compose.animation.core.c.i(150, 0, null, 6)), 1.0f), i0Var5, 0);
                                                            i0Var5.s(false);
                                                            return Unit.f87273a;
                                                        }
                                                        i0Var5.j0(-1099496071);
                                                        i0Var5.s(false);
                                                        in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) bVar14.get(numX.intValue());
                                                        androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
                                                        in.swiggy.android.widget.compose.kit.y yVarT = kc.t(h0Var, i0Var5);
                                                        boolean zE3 = Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle6.getValue()).i(), "MenuFilterBadgeUiItem");
                                                        if (zE3 && ((ld) y2Var8.getValue()).f35214a) {
                                                            i0Var5.j0(-1028964840);
                                                            Object objU37 = i0Var5.U();
                                                            if (objU37 == w0Var3) {
                                                                objU37 = new t6(6, h1Var16);
                                                                i0Var5.t0(objU37);
                                                            }
                                                            qVarB2 = androidx.compose.ui.layout.j1.b(qVarB3, (Function1) objU37);
                                                            i0Var5.s(false);
                                                        } else {
                                                            i0Var5.j0(-1028832935);
                                                            i0Var5.s(false);
                                                            qVarB2 = qVarB3;
                                                        }
                                                        boolean z32 = ((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle6.getValue()) instanceof in.swiggy.android.widget.menu.header.compose.kit.n1;
                                                        androidx.compose.runtime.y2 y2Var10 = y2Var9;
                                                        int i33 = ((Boolean) y2Var10.getValue()).booleanValue() ? 200 : 150;
                                                        if (!z31 || z32) {
                                                            i31 = 0;
                                                            i0Var5.j0(-1028157383);
                                                            i0Var5.s(false);
                                                            qVarD4 = qVarB3;
                                                        } else {
                                                            i0Var5.j0(-1028273912);
                                                            i0Var5.j0(468356887);
                                                            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                                                            i31 = 0;
                                                            i0Var5.s(false);
                                                            qVarD4 = androidx.compose.foundation.p.d(qVarB3, wVar2.Q1(), u0Var);
                                                            i0Var5.s(false);
                                                        }
                                                        androidx.compose.animation.core.w1 w1VarI2 = ((((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle6.getValue()) instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.r) || (((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle6.getValue()) instanceof in.swiggy.android.widget.menu.header.compose.kit.n1)) ? null : androidx.compose.animation.core.c.i(i33, i31, null, 6);
                                                        androidx.compose.animation.core.w1 w1VarI3 = (!((Boolean) y2Var10.getValue()).booleanValue() || (((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle6.getValue()) instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.r)) ? null : androidx.compose.animation.core.c.i(200, 0, null, 6);
                                                        if ((((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle6.getValue()) instanceof in.swiggy.android.widget.menu.header.compose.kit.n1) || (((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle6.getValue()) instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.r)) {
                                                            vVar = null;
                                                            w1VarI = null;
                                                        } else {
                                                            vVar = null;
                                                            w1VarI = androidx.compose.animation.core.c.i(i33, 0, null, 6);
                                                        }
                                                        androidx.compose.ui.q qVarThen3 = androidx.compose.foundation.lazy.grid.j.a(qVarB3, w1VarI2, w1VarI3, w1VarI).then(in.swiggy.android.widget.compose.kit.d0.a(h0Var, vVar, vVar, 7)).then(qVarD4);
                                                        if (i32 < 0 || numX.intValue() <= i32) {
                                                            i0Var5.j0(-1025700447);
                                                            i0Var5.s(false);
                                                            qVarH = qVarB3;
                                                        } else {
                                                            i0Var5.j0(-1025841745);
                                                            boolean zI11 = i0Var5.i(bVar16);
                                                            Object objU38 = i0Var5.U();
                                                            if (zI11 || objU38 == w0Var3) {
                                                                objU38 = new r8(bVar16, 8);
                                                                i0Var5.t0(objU38);
                                                            }
                                                            qVarH = androidx.compose.ui.graphics.i0.h(qVarB3, (Function1) objU38);
                                                            i0Var5.s(false);
                                                        }
                                                        androidx.compose.ui.q qVarThen4 = qVarThen3.then(qVarH).then(qVarB2);
                                                        if (z32) {
                                                            i0Var5.j0(-1025421788);
                                                            Object objU39 = i0Var5.U();
                                                            if (objU39 == w0Var3) {
                                                                objU39 = new t6(7, h1Var17);
                                                                i0Var5.t0(objU39);
                                                            }
                                                            qVarB3 = androidx.compose.ui.layout.j1.b(qVarB3, (Function1) objU39);
                                                            z30 = false;
                                                            i0Var5.s(false);
                                                        } else {
                                                            z30 = false;
                                                            i0Var5.j0(-1025116159);
                                                            i0Var5.s(false);
                                                        }
                                                        androidx.compose.ui.q qVarThen5 = qVarThen4.then(qVarB3);
                                                        androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z30);
                                                        int iHashCode3 = Long.hashCode(i0Var5.T);
                                                        androidx.compose.runtime.internal.k kVarM3 = i0Var5.m();
                                                        androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var5, qVarThen5);
                                                        androidx.compose.ui.node.g.N0.getClass();
                                                        Function0 function17 = androidx.compose.ui.node.f.b;
                                                        i0Var5.n0();
                                                        if (i0Var5.S) {
                                                            i0Var5.l(function17);
                                                        } else {
                                                            i0Var5.w0();
                                                        }
                                                        androidx.compose.runtime.j.r(i0Var5, z0VarD3, androidx.compose.ui.node.f.f7797g);
                                                        androidx.compose.runtime.j.r(i0Var5, kVarM3, androidx.compose.ui.node.f.f7796f);
                                                        androidx.compose.runtime.j.r(i0Var5, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                                                        androidx.compose.runtime.j.q(i0Var5, androidx.compose.ui.node.f.f7801k);
                                                        androidx.compose.runtime.j.r(i0Var5, qVarD6, androidx.compose.ui.node.f.f7794d);
                                                        androidx.compose.runtime.j.a(in.swiggy.android.widget.compose.kit.z.f70004a.a((in.swiggy.android.widget.compose.kit.m0) h1Var18.getValue()), androidx.compose.runtime.internal.g.d(-465436253, new in.swiggy.android.accounts.components.ui.screen.a(zE3, qVar4, aVar4, k0Var6, yVarT, y2VarCollectAsStateWithLifecycle6), i0Var5), i0Var5, 56);
                                                        i0Var5.s(true);
                                                    } else {
                                                        i0Var5.c0();
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            }, true, -272371671));
                                            return Unit.f87273a;
                                        }
                                    };
                                    pbVar3 = pbVar5;
                                    i0Var4.t0(obj7);
                                } else {
                                    obj7 = objU34;
                                    bVar11 = bVar12;
                                    pbVar3 = pbVar5;
                                }
                                k0Var3 = k0Var4;
                                in.swiggy.android.widget.grid.rxcards.view.di.b.c(aVar2, qVarB, yVar2, c2VarC, hVar, null, null, false, eVarA, (Function1) obj7, i0Var4, 196656, 464);
                                i0Var4 = i0Var4;
                                i0Var4.s(true);
                                z22 = false;
                            }
                            i0Var4.s(z22);
                            if (z25) {
                                i0Var4.j0(196298293);
                                com.payu.crashlogger.e.e(k0Var3, i0Var4, 6);
                                i0Var4.s(z22);
                            } else if (zBooleanValue && bVar11.isEmpty()) {
                                i0Var4.j0(1790421707);
                                if (!Intrinsics.e(gaVar, ga.f34975a)) {
                                    throw defpackage.w.y(196302871, i0Var4, false);
                                }
                                i0Var4.j0(196305557);
                                com.payu.crashlogger.e.e(k0Var3, i0Var4, 6);
                                i0Var4.s(false);
                                i0Var4.s(false);
                            } else {
                                if (r36 == 0 || !bVar11.isEmpty()) {
                                    z23 = false;
                                    i0Var4.j0(1713954751);
                                } else {
                                    i0Var4.j0(196341644);
                                    in.swiggy.android.dagger.e8 e8Var = pbVar3.G;
                                    in.swiggy.android.mvvm.services.k kVar = e8Var.f39566a;
                                    dagger.b bVar14 = e8Var.b;
                                    if (r36 instanceof ca) {
                                        ubVar = new ub(in.swiggy.android.searchresults.i.error_no_results, kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_title), kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_message), kVar.getString(in.swiggy.android.commonsui.ui.n.retry));
                                    } else if (r36 instanceof ea) {
                                        ubVar = new ub(in.swiggy.android.viewmodelfactoryutils.h.error_generic, kVar.getString(in.swiggy.android.compose.menu.c.menu_error_unsupported_title), kVar.getString(in.swiggy.android.compose.menu.c.menu_error_unsupported_message), null);
                                    } else {
                                        if (!(r36 instanceof da)) {
                                            androidx.work.impl.model.p.j();
                                            return null;
                                        }
                                        in.swiggy.android.viewmodelfactoryutils.f fVar3 = new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.viewmodelfactoryutils.h.error_generic, null);
                                        in.swiggy.android.viewmodelfactoryutils.error.e eVar2 = new in.swiggy.android.viewmodelfactoryutils.error.e(fVar3, (Function0) null, "menu", 6);
                                        bVar14.injectMembers(eVar2);
                                        in.swiggy.android.tejas.commons.error.s sVar = r36.f34819a;
                                        in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar2, sVar == null ? new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30) : sVar, new in.swiggy.android.logging.error.a("menu", "", null), null, false, 12);
                                        String string = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_title);
                                        int i26 = fVar3.f68431f;
                                        String str13 = fVar3.f68432g;
                                        if (str13 != null) {
                                            if (StringsKt.T(str13)) {
                                                str13 = null;
                                            }
                                            if (str13 != null) {
                                                string = str13;
                                            }
                                        }
                                        String string2 = fVar3.f68433h;
                                        if (string2 == null) {
                                            string2 = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_message);
                                        }
                                        String string3 = fVar3.f68434i;
                                        if (string3 == null) {
                                            string3 = kVar.getString(in.swiggy.android.commonsui.ui.n.retry);
                                        } else {
                                            if (StringsKt.T(string3)) {
                                                string3 = null;
                                            }
                                            if (string3 == null) {
                                                string3 = kVar.getString(in.swiggy.android.commonsui.ui.n.retry);
                                            }
                                        }
                                        ubVar = new ub(i26, string, string2, string3);
                                    }
                                    boolean zI9 = i0Var4.i(pbVar3);
                                    Object objU35 = i0Var4.U();
                                    if (zI9 || objU35 == w0Var2) {
                                        pbVar4 = pbVar3;
                                        objU35 = new MenuComposeScreenKt$MenuWidgetList$15$1$2$1(0, pbVar4, pb.class, "retryFirstPage", "retryFirstPage()V", 0);
                                        i0Var4.t0(objU35);
                                    } else {
                                        pbVar4 = pbVar3;
                                    }
                                    Function0 function14 = (Function0) ((kotlin.reflect.f) objU35);
                                    boolean zI10 = i0Var4.i(pbVar4);
                                    Object objU36 = i0Var4.U();
                                    if (zI10 || objU36 == w0Var2) {
                                        objU36 = new MenuComposeScreenKt$MenuWidgetList$15$1$3$1(0, pbVar4, pb.class, "onBackPressed", "onBackPressed()V", 0);
                                        i0Var4.t0(objU36);
                                    }
                                    kc.f(faVar, ubVar, function14, (Function0) ((kotlin.reflect.f) objU36), k0Var3, i0Var4, 24576);
                                    z23 = false;
                                }
                                i0Var4.s(z23);
                            }
                            if (!z27 || z26) {
                                z24 = false;
                                i0Var4.j0(1713954751);
                            } else {
                                i0Var4.j0(1792052152);
                                androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar2, androidx.compose.ui.b.b);
                                i0Var4.j0(468356887);
                                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                                z24 = false;
                                i0Var4.s(false);
                                androidx.compose.material.pullrefresh.d.b(z25, gVarT, qVarA, 0L, wVar.I(), i0Var4, 64);
                            }
                            i0Var4.s(z24);
                            i0Var4.s(true);
                        } else {
                            i0Var4.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var3), i0Var3, 56);
                z7 = true;
                i9 = i10;
                function4 = function8;
                i0Var = i0Var3;
            } else {
                androidx.compose.runtime.i0 i0Var4 = i0Var2;
                i0Var4.c0();
                i9 = i6;
                function4 = function3;
                z7 = z2;
                i0Var = i0Var4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.ta
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj5, Object obj6) {
                        ((Integer) obj6).getClass();
                        int iT = androidx.compose.runtime.j.t(i3 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i4);
                        mb.e(pbVar, bVar, jVar, z, aVar, qVar, z7, z3, z4, z5, f2, i9, function4, function2, (androidx.compose.runtime.m) obj5, iT, iT2, i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i7 |= 384;
        function3 = function1;
        i8 = i7 | (i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024);
        if ((i20 & 306783379) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (i0Var2.Z(i20 & 1, z6)) {
            if (i22 != 0) {
                i10 = 0;
            } else {
                i10 = i6;
            }
            w0Var = androidx.compose.runtime.l.f6605a;
            if (i23 != 0) {
                objU27 = i0Var2.U();
                if (objU27 == w0Var) {
                    objU27 = new a8(18);
                    i0Var2.t0(objU27);
                }
                function5 = (Function1) objU27;
            } else {
                function5 = function3;
            }
            objU = i0Var2.U();
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU);
            }
            h1Var = (androidx.compose.runtime.h1) objU;
            h1VarW = androidx.compose.runtime.t.w(bVar, i0Var2);
            bVar2 = (kotlinx.collections.immutable.b) h1Var.getValue();
            if (bVar2 == null) {
                bVar2 = bVar;
            }
            h1VarW2 = androidx.compose.runtime.t.w(bVar2, i0Var2);
            bVar3 = bVar2;
            y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(pbVar.Y1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(pbVar.T1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(pbVar.c0, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(pbVar.o2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            y2VarCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(pbVar.x1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                i0Var2.t0(objU2);
            }
            final in.swiggy.android.widget.compose.kit.k0 k0Var3 = (in.swiggy.android.widget.compose.kit.k0) objU2;
            objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(1.0f);
                i0Var2.t0(objU3);
            }
            bVar4 = (androidx.compose.animation.core.b) objU3;
            objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = Executors.newSingleThreadExecutor();
                i0Var2.t0(objU4);
            }
            executorService = (ExecutorService) objU4;
            zG = i0Var2.g(bVar3);
            Object objU210 = i0Var2.U();
            if (zG) {
                bVar3.getClass();
                arrayList = new ArrayList();
                i11 = 0;
                while (r4.hasNext()) {
                    i12 = i11 + 1;
                    if (i11 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    c2Var = (in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) obj4).f69889a.getValue();
                    if (c2Var instanceof in.swiggy.android.widget.dish.compose.kit.k0) {
                        in.swiggy.android.widget.dish.compose.kit.k0 k0Var4 = (in.swiggy.android.widget.dish.compose.kit.k0) c2Var;
                        j0Var = k0Var4.f70920f;
                        strM = k0Var4.f70917c;
                        y2Var2 = y2VarCollectAsStateWithLifecycle4;
                        if (j0Var.f70906d != MenuCategoryHeaderKind.CATEGORY) {
                            vbVar2 = null;
                        } else {
                            str7 = j0Var.x;
                            if (StringsKt.T(str7)) {
                                str7 = null;
                            }
                            if (str7 == null) {
                                str7 = j0Var.f70904a;
                            }
                            String str13 = str7;
                            str8 = j0Var.z;
                            if (str8 != null) {
                                if (StringsKt.T(str8)) {
                                    str8 = null;
                                }
                                if (str8 != null) {
                                    strM = defpackage.w.m(strM, "_", str8);
                                }
                            }
                            vbVar = new vb(i11 + "_" + strM, str13, j0Var.y, i11, j0Var.A, false, 32);
                            vbVar2 = vbVar;
                        }
                    } else {
                        y2Var2 = y2VarCollectAsStateWithLifecycle4;
                        if (c2Var instanceof in.swiggy.android.widget.menu.combo.item.compose.kit.e) {
                            eVar = (in.swiggy.android.widget.menu.combo.item.compose.kit.e) c2Var;
                            dVar = eVar.f75003f;
                            str5 = dVar.f74992f;
                            if (str5 != null) {
                                if (StringsKt.T(str5)) {
                                    str6 = str5;
                                } else {
                                    str6 = null;
                                }
                                if (str6 != null) {
                                    vbVar = new vb(i11 + "_" + eVar.f75000c, str6, dVar.f74991e, i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar.f74989c, 16);
                                    vbVar2 = vbVar;
                                }
                            }
                            vbVar2 = null;
                        } else if (c2Var instanceof in.swiggy.android.widget.grid.compose.i1) {
                            i1Var = (in.swiggy.android.widget.grid.compose.i1) c2Var;
                            bVar5 = i1Var.f71620d;
                            if (bVar5 != null) {
                                it = bVar5.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.grid.dish.first.compose.kit.r) {
                                            c0Var = i1Var.I;
                                            if (c0Var != null) {
                                                if (StringsKt.T(str3)) {
                                                    str4 = str3;
                                                } else {
                                                    str4 = null;
                                                }
                                                if (str4 != null) {
                                                    vbVar = new vb(i11 + "_" + i1Var.f71619c, str4, bVar5.size(), i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
                                                    vbVar2 = vbVar;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                it = bVar5.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.grid.dish.first.compose.kit.r) {
                                            c0Var = i1Var.I;
                                            if (c0Var != null) {
                                                if (StringsKt.T(str3)) {
                                                    str4 = str3;
                                                } else {
                                                    str4 = null;
                                                }
                                                if (str4 != null) {
                                                    vbVar = new vb(i11 + "_" + i1Var.f71619c, str4, bVar5.size(), i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
                                                    vbVar2 = vbVar;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            vbVar2 = null;
                        } else {
                            if (c2Var instanceof in.swiggy.android.widget.menu.reorder.compose.a0) {
                                if (StringsKt.T(str)) {
                                    str2 = str;
                                } else {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    vbVar = new vb(i11 + "_" + a0Var.f75713c, str2, a0Var.f75716f.size(), i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
                                    vbVar2 = vbVar;
                                }
                            }
                            vbVar2 = null;
                        }
                    }
                    if (vbVar2 != null) {
                        arrayList.add(vbVar2);
                    }
                    i11 = i12;
                    y2VarCollectAsStateWithLifecycle4 = y2Var2;
                }
                y2Var = y2VarCollectAsStateWithLifecycle4;
                i0Var2.t0(arrayList);
                obj = arrayList;
            } else {
                bVar3.getClass();
                arrayList = new ArrayList();
                i11 = 0;
                while (r4.hasNext()) {
                    i12 = i11 + 1;
                    if (i11 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    c2Var = (in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) obj4).f69889a.getValue();
                    if (c2Var instanceof in.swiggy.android.widget.dish.compose.kit.k0) {
                        in.swiggy.android.widget.dish.compose.kit.k0 k0Var5 = (in.swiggy.android.widget.dish.compose.kit.k0) c2Var;
                        j0Var = k0Var5.f70920f;
                        strM = k0Var5.f70917c;
                        y2Var2 = y2VarCollectAsStateWithLifecycle4;
                        if (j0Var.f70906d != MenuCategoryHeaderKind.CATEGORY) {
                            vbVar2 = null;
                        } else {
                            str7 = j0Var.x;
                            if (StringsKt.T(str7)) {
                                str7 = null;
                            }
                            if (str7 == null) {
                                str7 = j0Var.f70904a;
                            }
                            String str14 = str7;
                            str8 = j0Var.z;
                            if (str8 != null) {
                                if (StringsKt.T(str8)) {
                                    str8 = null;
                                }
                                if (str8 != null) {
                                    strM = defpackage.w.m(strM, "_", str8);
                                }
                            }
                            vbVar = new vb(i11 + "_" + strM, str14, j0Var.y, i11, j0Var.A, false, 32);
                            vbVar2 = vbVar;
                        }
                    } else {
                        y2Var2 = y2VarCollectAsStateWithLifecycle4;
                        if (c2Var instanceof in.swiggy.android.widget.menu.combo.item.compose.kit.e) {
                            eVar = (in.swiggy.android.widget.menu.combo.item.compose.kit.e) c2Var;
                            dVar = eVar.f75003f;
                            str5 = dVar.f74992f;
                            if (str5 != null) {
                                if (StringsKt.T(str5)) {
                                    str6 = str5;
                                } else {
                                    str6 = null;
                                }
                                if (str6 != null) {
                                    vbVar = new vb(i11 + "_" + eVar.f75000c, str6, dVar.f74991e, i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar.f74989c, 16);
                                    vbVar2 = vbVar;
                                }
                            }
                            vbVar2 = null;
                        } else if (c2Var instanceof in.swiggy.android.widget.grid.compose.i1) {
                            i1Var = (in.swiggy.android.widget.grid.compose.i1) c2Var;
                            bVar5 = i1Var.f71620d;
                            if (bVar5 != null) {
                                it = bVar5.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.grid.dish.first.compose.kit.r) {
                                            c0Var = i1Var.I;
                                            if (c0Var != null) {
                                                if (StringsKt.T(str3)) {
                                                    str4 = str3;
                                                } else {
                                                    str4 = null;
                                                }
                                                if (str4 != null) {
                                                    vbVar = new vb(i11 + "_" + i1Var.f71619c, str4, bVar5.size(), i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
                                                    vbVar2 = vbVar;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                it = bVar5.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.grid.dish.first.compose.kit.r) {
                                            c0Var = i1Var.I;
                                            if (c0Var != null) {
                                                if (StringsKt.T(str3)) {
                                                    str4 = str3;
                                                } else {
                                                    str4 = null;
                                                }
                                                if (str4 != null) {
                                                    vbVar = new vb(i11 + "_" + i1Var.f71619c, str4, bVar5.size(), i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
                                                    vbVar2 = vbVar;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            vbVar2 = null;
                        } else {
                            if (c2Var instanceof in.swiggy.android.widget.menu.reorder.compose.a0) {
                                if (StringsKt.T(str)) {
                                    str2 = str;
                                } else {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    vbVar = new vb(i11 + "_" + a0Var.f75713c, str2, a0Var.f75716f.size(), i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
                                    vbVar2 = vbVar;
                                }
                            }
                            vbVar2 = null;
                        }
                    }
                    if (vbVar2 != null) {
                        arrayList.add(vbVar2);
                    }
                    i11 = i12;
                    y2VarCollectAsStateWithLifecycle4 = y2Var2;
                }
                y2Var = y2VarCollectAsStateWithLifecycle4;
                i0Var2.t0(arrayList);
                obj = arrayList;
            }
            list = (List) obj;
            zG2 = i0Var2.g(bVar3);
            Object objU211 = i0Var2.U();
            if (zG2) {
                bVar3.getClass();
                arrayList2 = new ArrayList();
                i13 = 0;
                while (it2.hasNext()) {
                    next = it2.next();
                    i14 = i13 + 1;
                    if (i13 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    c2Var2 = (in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) next).f69889a.getValue();
                    if (c2Var2 instanceof in.swiggy.android.widget.dish.compose.kit.k0) {
                        in.swiggy.android.widget.dish.compose.kit.j0 j0Var3 = ((in.swiggy.android.widget.dish.compose.kit.k0) c2Var2).f70920f;
                        str11 = j0Var3.f70904a;
                        if (StringsKt.T(str11)) {
                            str11 = null;
                        }
                        it3 = it2;
                        if (str11 != null) {
                        }
                        if (wfVar != null) {
                            arrayList2.add(wfVar);
                        }
                        i13 = i14;
                    } else {
                        it3 = it2;
                        if (c2Var2 instanceof in.swiggy.android.widget.menu.combo.item.compose.kit.e) {
                            str10 = ((in.swiggy.android.widget.menu.combo.item.compose.kit.e) c2Var2).f75003f.f74988a;
                            if (StringsKt.T(str10)) {
                                str10 = null;
                            }
                            if (str10 != null) {
                                wfVar = new wf(str10, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i13);
                            }
                        } else if (!(c2Var2 instanceof in.swiggy.android.widget.grid.compose.i1)) {
                        }
                        if (wfVar != null) {
                            arrayList2.add(wfVar);
                        }
                        i13 = i14;
                    }
                    if (wfVar != null) {
                        arrayList2.add(wfVar);
                    }
                    i13 = i14;
                }
                i0Var2.t0(arrayList2);
                obj2 = arrayList2;
            } else {
                bVar3.getClass();
                arrayList2 = new ArrayList();
                i13 = 0;
                while (it2.hasNext()) {
                    next = it2.next();
                    i14 = i13 + 1;
                    if (i13 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    c2Var2 = (in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) next).f69889a.getValue();
                    if (c2Var2 instanceof in.swiggy.android.widget.dish.compose.kit.k0) {
                        in.swiggy.android.widget.dish.compose.kit.j0 j0Var4 = ((in.swiggy.android.widget.dish.compose.kit.k0) c2Var2).f70920f;
                        str11 = j0Var4.f70904a;
                        if (StringsKt.T(str11)) {
                            str11 = null;
                        }
                        it3 = it2;
                        if (str11 != null) {
                        }
                        if (wfVar != null) {
                            arrayList2.add(wfVar);
                        }
                        i13 = i14;
                    } else {
                        it3 = it2;
                        if (c2Var2 instanceof in.swiggy.android.widget.menu.combo.item.compose.kit.e) {
                            str10 = ((in.swiggy.android.widget.menu.combo.item.compose.kit.e) c2Var2).f75003f.f74988a;
                            if (StringsKt.T(str10)) {
                                str10 = null;
                            }
                            if (str10 != null) {
                                wfVar = new wf(str10, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i13);
                            }
                        } else if (!(c2Var2 instanceof in.swiggy.android.widget.grid.compose.i1)) {
                        }
                        if (wfVar != null) {
                            arrayList2.add(wfVar);
                        }
                        i13 = i14;
                    }
                    if (wfVar != null) {
                        arrayList2.add(wfVar);
                    }
                    i13 = i14;
                }
                i0Var2.t0(arrayList2);
                obj2 = arrayList2;
            }
            list2 = (List) obj2;
            zG3 = i0Var2.g(bVar3);
            objU5 = i0Var2.U();
            if (zG3) {
                it4 = bVar3.iterator();
                i15 = 0;
                while (true) {
                    if (!it4.hasNext()) {
                        i15 = -1;
                        break;
                    } else {
                        if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it4.next()).f69889a.getValue()).i(), "MenuFilterBadgeUiItem")) {
                            break;
                            break;
                        }
                        i15++;
                    }
                }
                objU5 = Integer.valueOf(i15);
                i0Var2.t0(objU5);
            } else {
                it4 = bVar3.iterator();
                i15 = 0;
                while (true) {
                    if (!it4.hasNext()) {
                        i15 = -1;
                        break;
                    } else {
                        if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it4.next()).f69889a.getValue()).i(), "MenuFilterBadgeUiItem")) {
                            break;
                            break;
                        }
                        i15++;
                    }
                }
                objU5 = Integer.valueOf(i15);
                i0Var2.t0(objU5);
            }
            iIntValue = ((Number) objU5).intValue();
            baVar = (ba) ((androidx.compose.runtime.w2) pbVar.d2).getValue();
            zG4 = i0Var2.g(bVar3) | i0Var2.g(baVar);
            objU6 = i0Var2.U();
            if (zG4) {
                if (baVar == null) {
                    numValueOf = null;
                } else {
                    it5 = bVar3.iterator();
                    i16 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i16 = -1;
                            break;
                        }
                        it6 = it5;
                        if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it5.next()).f69889a.getValue()).i(), "MenuFreebieUiItem")) {
                            break;
                            break;
                        } else {
                            i16++;
                            it5 = it6;
                        }
                    }
                    if (i16 >= 0) {
                        size = i16 + 1;
                    } else if (iIntValue >= 0) {
                        size = iIntValue + 1;
                    } else {
                        size = bVar3.size();
                    }
                    numValueOf = Integer.valueOf(size);
                }
                i0Var2.t0(numValueOf);
                objU6 = numValueOf;
            } else {
                if (baVar == null) {
                    numValueOf = null;
                } else {
                    it5 = bVar3.iterator();
                    i16 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i16 = -1;
                            break;
                        }
                        it6 = it5;
                        if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it5.next()).f69889a.getValue()).i(), "MenuFreebieUiItem")) {
                            break;
                            break;
                        } else {
                            i16++;
                            it5 = it6;
                        }
                    }
                    if (i16 >= 0) {
                        size = i16 + 1;
                    } else if (iIntValue >= 0) {
                        size = iIntValue + 1;
                    } else {
                        size = bVar3.size();
                    }
                    numValueOf = Integer.valueOf(size);
                }
                i0Var2.t0(numValueOf);
                objU6 = numValueOf;
            }
            num = (Integer) objU6;
            h1VarW3 = androidx.compose.runtime.t.w(num, i0Var2);
            h1VarW4 = androidx.compose.runtime.t.w(Integer.valueOf(i10), i0Var2);
            view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            zG5 = i0Var2.g((yb) y2Var.getValue());
            objU7 = i0Var2.U();
            if (zG5) {
                if (((yb) y2Var.getValue()).f35945a) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (((yb) y2Var.getValue()).b) {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    f3 = 16.0f;
                }
                objU7 = new in.swiggy.android.widget.menu.filter.badge.compose.q(f3, z8);
                i0Var2.t0(objU7);
            } else {
                if (((yb) y2Var.getValue()).f35945a) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (((yb) y2Var.getValue()).b) {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    f3 = 16.0f;
                }
                objU7 = new in.swiggy.android.widget.menu.filter.badge.compose.q(f3, z8);
                i0Var2.t0(objU7);
            }
            final in.swiggy.android.widget.menu.filter.badge.compose.q qVar3 = (in.swiggy.android.widget.menu.filter.badge.compose.q) objU7;
            objU8 = i0Var2.U();
            if (objU8 == w0Var) {
                objU8 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var2.t0(objU8);
            }
            h1Var2 = (androidx.compose.runtime.h1) objU8;
            objU9 = i0Var2.U();
            if (objU9 == w0Var) {
                objU9 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var2.t0(objU9);
            }
            h1Var3 = (androidx.compose.runtime.h1) objU9;
            objU10 = i0Var2.U();
            if (objU10 == w0Var) {
                obj3 = null;
                objU10 = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU10);
            } else {
                obj3 = null;
            }
            h1Var4 = (androidx.compose.runtime.h1) objU10;
            objU11 = i0Var2.U();
            if (objU11 == w0Var) {
                objU11 = androidx.compose.runtime.t.p(obj3);
                i0Var2.t0(objU11);
            }
            h1Var5 = (androidx.compose.runtime.h1) objU11;
            objU12 = i0Var2.U();
            if (objU12 == w0Var) {
                objU12 = androidx.compose.runtime.t.p(obj3);
                i0Var2.t0(objU12);
            }
            h1Var6 = (androidx.compose.runtime.h1) objU12;
            objU13 = i0Var2.U();
            if (objU13 == w0Var) {
                objU13 = androidx.compose.runtime.t.p(obj3);
                i0Var2.t0(objU13);
            }
            h1Var7 = (androidx.compose.runtime.h1) objU13;
            objU14 = i0Var2.U();
            if (objU14 == w0Var) {
                objU14 = androidx.compose.runtime.t.p(obj3);
                i0Var2.t0(objU14);
            }
            h1Var8 = (androidx.compose.runtime.h1) objU14;
            z9 = ((ld) y2VarCollectAsStateWithLifecycle3.getValue()).f35214a;
            zH = i0Var2.h(z9) | i0Var2.e(iIntValue) | i0Var2.g(num);
            objU15 = i0Var2.U();
            if (zH) {
                objU15 = androidx.compose.runtime.t.h(new pa(z9, iIntValue, jVar, num));
                i0Var2.t0(objU15);
            } else {
                objU15 = androidx.compose.runtime.t.h(new pa(z9, iIntValue, jVar, num));
                i0Var2.t0(objU15);
            }
            y2Var3 = (androidx.compose.runtime.y2) objU15;
            zH2 = i0Var2.h(z9);
            objU16 = i0Var2.U();
            if (zH2) {
                objU16 = androidx.compose.runtime.t.h(new qa(z9, h1Var6, h1Var7, h1Var5, 0));
                i0Var2.t0(objU16);
            } else {
                objU16 = androidx.compose.runtime.t.h(new qa(z9, h1Var6, h1Var7, h1Var5, 0));
                i0Var2.t0(objU16);
            }
            y2Var4 = (androidx.compose.runtime.y2) objU16;
            zI = i0Var2.i(pbVar) | i0Var2.g(h1VarW) | i0Var2.i(bVar4);
            objU17 = i0Var2.U();
            if (zI) {
                function6 = function5;
                MenuComposeScreenKt$MenuWidgetList$3$1 menuComposeScreenKt$MenuWidgetList$3$2 = new MenuComposeScreenKt$MenuWidgetList$3$1(pbVar, bVar4, h1VarW, h1Var, null);
                i0Var2.t0(menuComposeScreenKt$MenuWidgetList$3$2);
                objU17 = menuComposeScreenKt$MenuWidgetList$3$2;
            } else {
                function6 = function5;
                MenuComposeScreenKt$MenuWidgetList$3$1 menuComposeScreenKt$MenuWidgetList$3$3 = new MenuComposeScreenKt$MenuWidgetList$3$1(pbVar, bVar4, h1VarW, h1Var, null);
                i0Var2.t0(menuComposeScreenKt$MenuWidgetList$3$3);
                objU17 = menuComposeScreenKt$MenuWidgetList$3$3;
            }
            androidx.compose.runtime.j.i(pbVar, bVar4, (Function2) objU17, i0Var2);
            fVar = (in.swiggy.android.widget.menu.cross.sell.compose.factory.f) y2VarCollectAsStateWithLifecycle.getValue();
            boolean zG13 = i0Var2.g(y2VarCollectAsStateWithLifecycle) | i0Var2.i(r30) | i0Var2.i(pbVar) | i0Var2.g(h1VarW2) | i0Var2.g(r27);
            i17 = i20 & 896;
            if (i17 == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            zG6 = zG13 | z10 | i0Var2.g(h1VarW4);
            Object objU32 = i0Var2.U();
            if (zG6) {
                bVar6 = bVar4;
                c2 = 256;
                y2Var5 = y2VarCollectAsStateWithLifecycle;
                fVar2 = fVar;
                menuComposeScreenKt$MenuWidgetList$4$1 = new MenuComposeScreenKt$MenuWidgetList$4$1(pbVar, h1VarW2, h1VarW3, jVar, h1VarW4, y2Var5, view, null);
                i0Var2.t0(menuComposeScreenKt$MenuWidgetList$4$1);
            } else {
                bVar6 = bVar4;
                c2 = 256;
                y2Var5 = y2VarCollectAsStateWithLifecycle;
                fVar2 = fVar;
                menuComposeScreenKt$MenuWidgetList$4$1 = new MenuComposeScreenKt$MenuWidgetList$4$1(pbVar, h1VarW2, h1VarW3, jVar, h1VarW4, y2Var5, view, null);
                i0Var2.t0(menuComposeScreenKt$MenuWidgetList$4$1);
            }
            androidx.compose.runtime.j.g(i0Var2, fVar2, (Function2) menuComposeScreenKt$MenuWidgetList$4$1);
            kd kdVar2 = (kd) y2VarCollectAsStateWithLifecycle2.getValue();
            boolean zG14 = i0Var2.g(y2VarCollectAsStateWithLifecycle2) | i0Var2.g(r5) | i0Var2.i(pbVar) | i0Var2.g(y2Var5);
            if (i17 == c2) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zG14 | z11;
            objU18 = i0Var2.U();
            if (z12) {
                jVar2 = jVar;
                bVar7 = r5;
                MenuComposeScreenKt$MenuWidgetList$5$1 menuComposeScreenKt$MenuWidgetList$5$2 = new MenuComposeScreenKt$MenuWidgetList$5$1(bVar7, pbVar, jVar2, y2VarCollectAsStateWithLifecycle2, h1Var8, y2Var5, null);
                pbVar2 = pbVar;
                h1Var9 = h1Var8;
                z13 = false;
                i0Var2.t0(menuComposeScreenKt$MenuWidgetList$5$2);
                objU18 = menuComposeScreenKt$MenuWidgetList$5$2;
            } else {
                jVar2 = jVar;
                bVar7 = r5;
                MenuComposeScreenKt$MenuWidgetList$5$1 menuComposeScreenKt$MenuWidgetList$5$3 = new MenuComposeScreenKt$MenuWidgetList$5$1(bVar7, pbVar, jVar2, y2VarCollectAsStateWithLifecycle2, h1Var8, y2Var5, null);
                pbVar2 = pbVar;
                h1Var9 = h1Var8;
                z13 = false;
                i0Var2.t0(menuComposeScreenKt$MenuWidgetList$5$3);
                objU18 = menuComposeScreenKt$MenuWidgetList$5$3;
            }
            androidx.compose.runtime.j.i(kdVar2, bVar7, (Function2) objU18, i0Var2);
            Boolean boolValueOf3 = Boolean.valueOf(bVar7.isEmpty());
            Integer numValueOf4 = Integer.valueOf(iIntValue);
            Boolean boolValueOf4 = Boolean.valueOf(((ld) y2VarCollectAsStateWithLifecycle3.getValue()).f35214a);
            zG7 = i0Var2.g(bVar7) | i0Var2.g(y2VarCollectAsStateWithLifecycle3) | i0Var2.e(iIntValue);
            objU19 = i0Var2.U();
            if (zG7) {
                bVar8 = bVar7;
                h1Var10 = h1Var2;
                objU19 = new MenuComposeScreenKt$MenuWidgetList$6$1(bVar8, iIntValue, y2VarCollectAsStateWithLifecycle3, h1Var10, h1Var6, h1Var7, h1Var3, null);
                i18 = iIntValue;
                i0Var2.t0(objU19);
            } else {
                bVar8 = bVar7;
                h1Var10 = h1Var2;
                objU19 = new MenuComposeScreenKt$MenuWidgetList$6$1(bVar8, iIntValue, y2VarCollectAsStateWithLifecycle3, h1Var10, h1Var6, h1Var7, h1Var3, null);
                i18 = iIntValue;
                i0Var2.t0(objU19);
            }
            androidx.compose.runtime.j.h(boolValueOf3, numValueOf4, boolValueOf4, (Function2) objU19, i0Var2);
            Function1 function9 = function6;
            h1VarW5 = androidx.compose.runtime.t.w(function9, i0Var2);
            zG8 = i0Var2.g(y2Var3) | i0Var2.g(y2Var4) | i0Var2.g(h1VarW5);
            objU20 = i0Var2.U();
            if (zG8) {
                androidx.compose.runtime.h1 h1Var13 = h1Var10;
                objU20 = new MenuComposeScreenKt$MenuWidgetList$7$1(y2Var3, y2Var4, h1Var13, h1Var3, h1Var4, h1VarW5, null);
                h1Var11 = h1Var13;
                i0Var2.t0(objU20);
            } else {
                androidx.compose.runtime.h1 h1Var14 = h1Var10;
                objU20 = new MenuComposeScreenKt$MenuWidgetList$7$1(y2Var3, y2Var4, h1Var14, h1Var3, h1Var4, h1VarW5, null);
                h1Var11 = h1Var14;
                i0Var2.t0(objU20);
            }
            androidx.compose.runtime.j.i(y2Var3, y2Var4, (Function2) objU20, i0Var2);
            zI2 = i0Var2.i(pbVar2) | i0Var2.i(list);
            objU21 = i0Var2.U();
            if (zI2) {
                dVar2 = null;
                objU21 = new MenuComposeScreenKt$MenuWidgetList$8$1(pbVar2, list, null);
                i0Var2.t0(objU21);
            } else {
                dVar2 = null;
                objU21 = new MenuComposeScreenKt$MenuWidgetList$8$1(pbVar2, list, null);
                i0Var2.t0(objU21);
            }
            androidx.compose.runtime.j.g(i0Var2, list, (Function2) objU21);
            if (i17 == c2) {
                z14 = true;
            } else {
                z14 = z13;
            }
            zI3 = z14 | i0Var2.i(pbVar2);
            objU22 = i0Var2.U();
            if (zI3) {
                objU22 = new MenuComposeScreenKt$MenuWidgetList$9$1(jVar2, pbVar2, dVar2);
                i0Var2.t0(objU22);
            } else {
                objU22 = new MenuComposeScreenKt$MenuWidgetList$9$1(jVar2, pbVar2, dVar2);
                i0Var2.t0(objU22);
            }
            androidx.compose.runtime.j.i(yVar, pbVar2, (Function2) objU22, i0Var2);
            if (i17 == c2) {
                z15 = true;
            } else {
                z15 = z13;
            }
            if ((i8 & 7168) == 2048) {
                z16 = true;
            } else {
                z16 = false;
            }
            z17 = z15 | z16;
            objU23 = i0Var2.U();
            if (z17) {
                function7 = function2;
                objU23 = new MenuComposeScreenKt$MenuWidgetList$10$1(function7, jVar2, dVar2);
                i0Var2.t0(objU23);
            } else {
                function7 = function2;
                objU23 = new MenuComposeScreenKt$MenuWidgetList$10$1(function7, jVar2, dVar2);
                i0Var2.t0(objU23);
            }
            androidx.compose.runtime.j.i(yVar, function7, (Function2) objU23, i0Var2);
            if (i17 == c2) {
                z18 = true;
            } else {
                z18 = false;
            }
            objU24 = i0Var2.U();
            if (z18) {
                objU24 = new MenuComposeScreenKt$MenuWidgetList$11$1(jVar2, h1Var11, dVar2);
                i0Var2.t0(objU24);
            } else {
                objU24 = new MenuComposeScreenKt$MenuWidgetList$11$1(jVar2, h1Var11, dVar2);
                i0Var2.t0(objU24);
            }
            androidx.compose.runtime.j.g(i0Var2, yVar, (Function2) objU24);
            dVar3 = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
            numValueOf2 = Integer.valueOf(i18);
            Float fValueOf2 = Float.valueOf(dVar3.l0());
            boolean zE2 = i0Var2.e(i18);
            if (i17 == c2) {
                z19 = true;
            } else {
                z19 = false;
            }
            zG9 = zE2 | z19 | i0Var2.g(dVar3);
            Object objU33 = i0Var2.U();
            if (zG9) {
                num2 = numValueOf2;
                menuComposeScreenKt$MenuWidgetList$12$1 = new MenuComposeScreenKt$MenuWidgetList$12$1(i18, h1Var3, jVar2, dVar3, null);
                i0Var2.t0(menuComposeScreenKt$MenuWidgetList$12$1);
            } else {
                num2 = numValueOf2;
                menuComposeScreenKt$MenuWidgetList$12$1 = new MenuComposeScreenKt$MenuWidgetList$12$1(i18, h1Var3, jVar2, dVar3, null);
                i0Var2.t0(menuComposeScreenKt$MenuWidgetList$12$1);
            }
            androidx.compose.runtime.j.h(yVar, num2, fValueOf2, (Function2) menuComposeScreenKt$MenuWidgetList$12$1, i0Var2);
            Object[] objArr2 = {yVar, list2, Integer.valueOf(i10), Float.valueOf(dVar3.l0())};
            if (i17 == 256) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean zI6 = z20 | i0Var2.i(list2);
            if ((i8 & 112) == 32) {
                z21 = true;
            } else {
                z21 = false;
            }
            zG10 = zI6 | z21 | i0Var2.g(dVar3) | i0Var2.i(pbVar2);
            objU25 = i0Var2.U();
            if (zG10) {
                MenuComposeScreenKt$MenuWidgetList$13$1 menuComposeScreenKt$MenuWidgetList$13$2 = new MenuComposeScreenKt$MenuWidgetList$13$1(jVar, list2, i10, dVar3, pbVar2, h1Var4, null);
                i0Var2.t0(menuComposeScreenKt$MenuWidgetList$13$2);
                objU25 = menuComposeScreenKt$MenuWidgetList$13$2;
            } else {
                MenuComposeScreenKt$MenuWidgetList$13$1 menuComposeScreenKt$MenuWidgetList$13$3 = new MenuComposeScreenKt$MenuWidgetList$13$1(jVar, list2, i10, dVar3, pbVar2, h1Var4, null);
                i0Var2.t0(menuComposeScreenKt$MenuWidgetList$13$3);
                objU25 = menuComposeScreenKt$MenuWidgetList$13$3;
            }
            androidx.compose.runtime.j.j(objArr2, (Function2) objU25, i0Var2);
            zI4 = i0Var2.i(executorService);
            objU26 = i0Var2.U();
            if (zI4) {
                objU26 = new ra(executorService, 0);
                i0Var2.t0(objU26);
            } else {
                objU26 = new ra(executorService, 0);
                i0Var2.t0(objU26);
            }
            androidx.compose.runtime.j.e(executorService, (Function1) objU26, i0Var2);
            final androidx.compose.animation.core.b bVar11 = bVar6;
            final kotlinx.collections.immutable.b bVar12 = bVar8;
            final int i25 = i18;
            androidx.compose.runtime.i0 i0Var5 = i0Var2;
            androidx.compose.runtime.j.a(androidx.compose.foundation.text.s.f5033a.a(executorService), androidx.compose.runtime.internal.g.d(83398333, new Function2() { // from class: in.swiggy.android.compose.screen.host.sa
                /* JADX WARN: Code duplicated, block: B:102:0x038c  */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    long jA;
                    pb pbVar3;
                    final kotlinx.collections.immutable.b bVar13;
                    androidx.compose.foundation.layout.k0 k0Var6;
                    boolean z22;
                    boolean z23;
                    ub ubVar;
                    pb pbVar4;
                    boolean z24;
                    Object obj7;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj5;
                    int iIntValue2 = ((Integer) obj6).intValue();
                    androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var6.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                        in.swiggy.android.widget.list.paging.j jVar3 = jVar;
                        boolean zG15 = i0Var6.g(jVar3);
                        Object objU34 = i0Var6.U();
                        androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zG15 || objU34 == w0Var2) {
                            objU34 = new w3(jVar3, 1);
                            i0Var6.t0(objU34);
                        }
                        androidx.compose.material.pullrefresh.g gVarT = in.swiggy.android.commons.utils.c.T(false, (Function0) objU34, i0Var6, 6);
                        final pb pbVar5 = pbVar;
                        boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.w2) pbVar5.Z1).getValue()).booleanValue();
                        ga gaVar = (ga) ((androidx.compose.runtime.w2) pbVar5.b2).getValue();
                        fa faVar = (fa) ((androidx.compose.runtime.w2) pbVar5.c2).getValue();
                        boolean z25 = z;
                        kotlinx.collections.immutable.b bVar14 = bVar12;
                        boolean z26 = z25 || (zBooleanValue && bVar14.isEmpty());
                        androidx.compose.foundation.layout.k0 k0Var7 = androidx.compose.foundation.layout.n2.f3607c;
                        androidx.compose.ui.q qVarThen = qVar.then(k0Var7);
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        boolean z27 = z4;
                        androidx.compose.ui.q qVarThen2 = qVarThen.then((!z27 || z26) ? nVar : androidx.compose.material.pullrefresh.e.a(nVar, gVarT, true));
                        final boolean z28 = z3;
                        if (z28) {
                            i0Var6.j0(2029762308);
                            i0Var6.s(false);
                            jA = androidx.compose.ui.graphics.a0.f7014j;
                        } else {
                            i0Var6.j0(2029833329);
                            i0Var6.j0(468356887);
                            jA = com.airbnb.lottie.compose.a.a(i0Var6, false, (in.swiggy.android.dls.compose.theme.w) i0Var6.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                        }
                        androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarThen2, jA, androidx.compose.ui.graphics.i0.b);
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode = Long.hashCode(i0Var6.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var6.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var6, qVarD);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var6.n0();
                        if (i0Var6.S) {
                            i0Var6.l(function0);
                        } else {
                            i0Var6.w0();
                        }
                        Function2 function10 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var6, z0VarD, function10);
                        Function2 function11 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var6, kVarM, function11);
                        Integer numValueOf5 = Integer.valueOf(iHashCode);
                        Function2 function12 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var6, numValueOf5, function12);
                        Function1 function13 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var6, function13);
                        androidx.compose.ui.n nVar2 = nVar;
                        Function2 function14 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var6, qVarD2, function14);
                        if (bVar14.isEmpty() || z25) {
                            pbVar3 = pbVar5;
                            bVar13 = bVar14;
                            k0Var6 = k0Var7;
                            nVar2 = nVar2;
                            z22 = false;
                            i0Var6.j0(1713954751);
                        } else {
                            i0Var6.j0(1780931863);
                            androidx.compose.ui.q qVarL = in.swiggy.android.widget.compose.kit.e.l(k0Var7);
                            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                            int iHashCode2 = Long.hashCode(i0Var6.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var6.m();
                            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var6, qVarL);
                            i0Var6.n0();
                            if (i0Var6.S) {
                                i0Var6.l(function0);
                            } else {
                                i0Var6.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var6, z0VarD2, function10);
                            androidx.compose.runtime.j.r(i0Var6, kVarM2, function11);
                            androidx.activity.a.u(iHashCode2, i0Var6, function12, i0Var6, function13);
                            androidx.compose.runtime.j.r(i0Var6, qVarD3, function14);
                            androidx.compose.foundation.e eVarA = androidx.compose.foundation.w1.a(i0Var6);
                            Object objU35 = i0Var6.U();
                            if (objU35 == w0Var2) {
                                objU35 = new t6(5, h1Var5);
                                i0Var6.t0(objU35);
                            }
                            androidx.compose.ui.q qVarB = androidx.compose.ui.layout.j1.b(k0Var7, (Function1) objU35);
                            androidx.compose.foundation.lazy.grid.a aVar2 = new androidx.compose.foundation.lazy.grid.a(1);
                            androidx.compose.foundation.lazy.grid.y yVar2 = jVar3.b;
                            androidx.compose.foundation.layout.c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7);
                            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, new androidx.appcompat.app.c0(false));
                            if (!z5) {
                                eVarA = null;
                            }
                            boolean zG16 = i0Var6.g(bVar14);
                            final Integer num3 = num;
                            boolean zG17 = zG16 | i0Var6.g(num3);
                            final ba baVar2 = baVar;
                            boolean zI7 = zG17 | i0Var6.i(baVar2) | i0Var6.i(pbVar5) | i0Var6.h(z28);
                            final int i26 = i25;
                            boolean zE3 = zI7 | i0Var6.e(i26);
                            final androidx.compose.animation.core.b bVar15 = bVar11;
                            boolean zI8 = zE3 | i0Var6.i(bVar15) | i0Var6.h(true);
                            final androidx.compose.runtime.y2 y2Var6 = y2VarCollectAsStateWithLifecycle3;
                            boolean zG18 = zI8 | i0Var6.g(y2Var6);
                            final androidx.compose.runtime.y2 y2Var7 = y2VarCollectAsStateWithLifecycle6;
                            boolean zG19 = zG18 | i0Var6.g(y2Var7);
                            final in.swiggy.android.widget.menu.filter.badge.compose.q qVar4 = qVar3;
                            boolean zG110 = zG19 | i0Var6.g(qVar4);
                            final in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                            boolean zI9 = zG110 | i0Var6.i(aVar3);
                            Object objU36 = i0Var6.U();
                            if (zI9 || objU36 == w0Var2) {
                                final androidx.compose.runtime.h1 h1Var15 = h1Var6;
                                final androidx.compose.runtime.h1 h1Var16 = h1Var7;
                                final androidx.compose.runtime.h1 h1Var17 = h1Var9;
                                final in.swiggy.android.widget.compose.kit.k0 k0Var8 = k0Var3;
                                bVar13 = bVar14;
                                obj7 = new Function1() { // from class: in.swiggy.android.compose.screen.host.va
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj8) {
                                        androidx.compose.foundation.lazy.grid.h hVar2 = (androidx.compose.foundation.lazy.grid.h) obj8;
                                        hVar2.getClass();
                                        final kotlinx.collections.immutable.b bVar16 = bVar13;
                                        int size2 = bVar16.size();
                                        final int i27 = 0;
                                        final Integer num4 = num3;
                                        final int i28 = 1;
                                        int i29 = size2 + (num4 != null ? 1 : 0);
                                        Function1 function15 = new Function1() { // from class: in.swiggy.android.compose.screen.host.wa
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj9) {
                                                Object objI;
                                                int i210 = i27;
                                                kotlinx.collections.immutable.b bVar17 = bVar16;
                                                Integer num5 = num4;
                                                int iIntValue3 = ((Integer) obj9).intValue();
                                                switch (i210) {
                                                    case 0:
                                                        Integer numX = kc.x(iIntValue3, num5);
                                                        return numX != null ? kc.q((in.swiggy.android.widget.compose.kit.h0) bVar17.get(numX.intValue())) : "menu_empty_filter";
                                                    default:
                                                        Integer numX2 = kc.x(iIntValue3, num5);
                                                        return (numX2 == null || (objI = ((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) bVar17.get(numX2.intValue())).f69889a.getValue()).i()) == null) ? "menu_empty_filter" : objI;
                                                }
                                            }
                                        };
                                        Function1 function16 = new Function1() { // from class: in.swiggy.android.compose.screen.host.wa
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj9) {
                                                Object objI;
                                                int i210 = i28;
                                                kotlinx.collections.immutable.b bVar17 = bVar16;
                                                Integer num5 = num4;
                                                int iIntValue3 = ((Integer) obj9).intValue();
                                                switch (i210) {
                                                    case 0:
                                                        Integer numX = kc.x(iIntValue3, num5);
                                                        return numX != null ? kc.q((in.swiggy.android.widget.compose.kit.h0) bVar17.get(numX.intValue())) : "menu_empty_filter";
                                                    default:
                                                        Integer numX2 = kc.x(iIntValue3, num5);
                                                        return (numX2 == null || (objI = ((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) bVar17.get(numX2.intValue())).f69889a.getValue()).i()) == null) ? "menu_empty_filter" : objI;
                                                }
                                            }
                                        };
                                        final int i210 = i26;
                                        final androidx.compose.animation.core.b bVar17 = bVar15;
                                        final androidx.compose.runtime.h1 h1Var18 = h1Var15;
                                        final androidx.compose.runtime.h1 h1Var19 = h1Var16;
                                        final androidx.compose.runtime.h1 h1Var110 = h1Var17;
                                        final androidx.compose.runtime.y2 y2Var8 = y2Var6;
                                        final androidx.compose.runtime.y2 y2Var9 = y2Var7;
                                        final ba baVar3 = baVar2;
                                        final pb pbVar6 = pbVar5;
                                        final in.swiggy.android.widget.compose.factory.a aVar4 = aVar3;
                                        final in.swiggy.android.widget.compose.kit.k0 k0Var9 = k0Var8;
                                        final in.swiggy.android.widget.menu.filter.badge.compose.q qVar5 = qVar4;
                                        final boolean z29 = z28;
                                        hVar2.n(i29, function15, null, function16, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.d() { // from class: in.swiggy.android.compose.screen.host.xa
                                            @Override // kotlin.jvm.functions.d
                                            public final Object invoke(Object obj9, Object obj10, Object obj11, Object obj12) {
                                                int i30;
                                                androidx.compose.ui.q qVarB2;
                                                int i31;
                                                androidx.compose.ui.q qVarD4;
                                                in.swiggy.android.widget.compose.kit.v vVar;
                                                androidx.compose.animation.core.w1 w1VarI;
                                                androidx.compose.ui.q qVarH;
                                                boolean z30;
                                                in.swiggy.android.widget.menu.empty.filter.compose.f eVar2;
                                                androidx.compose.ui.q qVarD5;
                                                androidx.compose.foundation.lazy.grid.j jVar4 = (androidx.compose.foundation.lazy.grid.j) obj9;
                                                int iIntValue3 = ((Integer) obj10).intValue();
                                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj11;
                                                int iIntValue4 = ((Integer) obj12).intValue();
                                                jVar4.getClass();
                                                if ((iIntValue4 & 6) == 0) {
                                                    i30 = (((androidx.compose.runtime.i0) mVar3).g(jVar4) ? 4 : 2) | iIntValue4;
                                                } else {
                                                    i30 = iIntValue4;
                                                }
                                                if ((iIntValue4 & 48) == 0) {
                                                    i30 |= ((androidx.compose.runtime.i0) mVar3).e(iIntValue3) ? 32 : 16;
                                                }
                                                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar3;
                                                if (i0Var7.Z(i30 & 1, (i30 & 147) != 146)) {
                                                    Integer numX = kc.x(iIntValue3, num4);
                                                    androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
                                                    androidx.compose.ui.q qVarB3 = androidx.compose.ui.n.b;
                                                    boolean z31 = z29;
                                                    int i32 = i210;
                                                    androidx.compose.animation.core.b bVar18 = bVar17;
                                                    androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                                                    if (numX == null) {
                                                        i0Var7.j0(-1031027487);
                                                        ba baVar4 = baVar3;
                                                        if (baVar4 == null) {
                                                            i0Var7.s(false);
                                                            return Unit.f87273a;
                                                        }
                                                        ArrayList arrayList3 = baVar4.f34687a;
                                                        if (arrayList3.size() > 1) {
                                                            eVar2 = in.swiggy.android.widget.menu.empty.filter.compose.c.f75160a;
                                                        } else {
                                                            eVar2 = (!baVar4.b && arrayList3.size() == 1) ? new in.swiggy.android.widget.menu.empty.filter.compose.e((String) CollectionsKt.U(arrayList3)) : in.swiggy.android.widget.menu.empty.filter.compose.d.f75161a;
                                                        }
                                                        pb pbVar7 = pbVar6;
                                                        boolean zI10 = i0Var7.i(pbVar7);
                                                        Object objU37 = i0Var7.U();
                                                        if (zI10 || objU37 == w0Var3) {
                                                            objU37 = new la(pbVar7, 6);
                                                            i0Var7.t0(objU37);
                                                        }
                                                        Function0 function17 = (Function0) objU37;
                                                        if (z31) {
                                                            i0Var7.j0(-1030627928);
                                                            i0Var7.j0(468356887);
                                                            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var7.k(in.swiggy.android.dls.compose.theme.i0.b);
                                                            i0Var7.s(false);
                                                            qVarD5 = androidx.compose.foundation.p.d(qVarB3, wVar.Q1(), u0Var);
                                                            i0Var7.s(false);
                                                        } else {
                                                            i0Var7.j0(-1030479655);
                                                            i0Var7.s(false);
                                                            qVarD5 = qVarB3;
                                                        }
                                                        if (i32 >= 0) {
                                                            i0Var7.j0(-1030232089);
                                                            boolean zI11 = i0Var7.i(bVar18);
                                                            Object objU38 = i0Var7.U();
                                                            if (zI11 || objU38 == w0Var3) {
                                                                objU38 = new r8(bVar18, 7);
                                                                i0Var7.t0(objU38);
                                                            }
                                                            qVarB3 = androidx.compose.ui.graphics.i0.h(qVarB3, (Function1) objU38);
                                                            i0Var7.s(false);
                                                        } else {
                                                            i0Var7.j0(-1030082855);
                                                            i0Var7.s(false);
                                                        }
                                                        com.google.common.util.concurrent.c.e(eVar2, function17, androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.lazy.grid.j.a(qVarD5.then(qVarB3), androidx.compose.animation.core.c.i(150, 0, null, 6), androidx.compose.animation.core.c.i(150, 0, null, 6), androidx.compose.animation.core.c.i(150, 0, null, 6)), 1.0f), i0Var7, 0);
                                                        i0Var7.s(false);
                                                        return Unit.f87273a;
                                                    }
                                                    i0Var7.j0(-1099496071);
                                                    i0Var7.s(false);
                                                    in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) bVar16.get(numX.intValue());
                                                    androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var7, 0, 7);
                                                    in.swiggy.android.widget.compose.kit.y yVarT = kc.t(h0Var, i0Var7);
                                                    boolean zE4 = Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle7.getValue()).i(), "MenuFilterBadgeUiItem");
                                                    if (zE4 && ((ld) y2Var8.getValue()).f35214a) {
                                                        i0Var7.j0(-1028964840);
                                                        Object objU39 = i0Var7.U();
                                                        if (objU39 == w0Var3) {
                                                            objU39 = new t6(6, h1Var18);
                                                            i0Var7.t0(objU39);
                                                        }
                                                        qVarB2 = androidx.compose.ui.layout.j1.b(qVarB3, (Function1) objU39);
                                                        i0Var7.s(false);
                                                    } else {
                                                        i0Var7.j0(-1028832935);
                                                        i0Var7.s(false);
                                                        qVarB2 = qVarB3;
                                                    }
                                                    boolean z32 = ((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof in.swiggy.android.widget.menu.header.compose.kit.n1;
                                                    androidx.compose.runtime.y2 y2Var10 = y2Var9;
                                                    int i33 = ((Boolean) y2Var10.getValue()).booleanValue() ? 200 : 150;
                                                    if (!z31 || z32) {
                                                        i31 = 0;
                                                        i0Var7.j0(-1028157383);
                                                        i0Var7.s(false);
                                                        qVarD4 = qVarB3;
                                                    } else {
                                                        i0Var7.j0(-1028273912);
                                                        i0Var7.j0(468356887);
                                                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var7.k(in.swiggy.android.dls.compose.theme.i0.b);
                                                        i31 = 0;
                                                        i0Var7.s(false);
                                                        qVarD4 = androidx.compose.foundation.p.d(qVarB3, wVar2.Q1(), u0Var);
                                                        i0Var7.s(false);
                                                    }
                                                    androidx.compose.animation.core.w1 w1VarI2 = ((((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.r) || (((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof in.swiggy.android.widget.menu.header.compose.kit.n1)) ? null : androidx.compose.animation.core.c.i(i33, i31, null, 6);
                                                    androidx.compose.animation.core.w1 w1VarI3 = (!((Boolean) y2Var10.getValue()).booleanValue() || (((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.r)) ? null : androidx.compose.animation.core.c.i(200, 0, null, 6);
                                                    if ((((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof in.swiggy.android.widget.menu.header.compose.kit.n1) || (((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle7.getValue()) instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.r)) {
                                                        vVar = null;
                                                        w1VarI = null;
                                                    } else {
                                                        vVar = null;
                                                        w1VarI = androidx.compose.animation.core.c.i(i33, 0, null, 6);
                                                    }
                                                    androidx.compose.ui.q qVarThen3 = androidx.compose.foundation.lazy.grid.j.a(qVarB3, w1VarI2, w1VarI3, w1VarI).then(in.swiggy.android.widget.compose.kit.d0.a(h0Var, vVar, vVar, 7)).then(qVarD4);
                                                    if (i32 < 0 || numX.intValue() <= i32) {
                                                        i0Var7.j0(-1025700447);
                                                        i0Var7.s(false);
                                                        qVarH = qVarB3;
                                                    } else {
                                                        i0Var7.j0(-1025841745);
                                                        boolean zI12 = i0Var7.i(bVar18);
                                                        Object objU310 = i0Var7.U();
                                                        if (zI12 || objU310 == w0Var3) {
                                                            objU310 = new r8(bVar18, 8);
                                                            i0Var7.t0(objU310);
                                                        }
                                                        qVarH = androidx.compose.ui.graphics.i0.h(qVarB3, (Function1) objU310);
                                                        i0Var7.s(false);
                                                    }
                                                    androidx.compose.ui.q qVarThen4 = qVarThen3.then(qVarH).then(qVarB2);
                                                    if (z32) {
                                                        i0Var7.j0(-1025421788);
                                                        Object objU311 = i0Var7.U();
                                                        if (objU311 == w0Var3) {
                                                            objU311 = new t6(7, h1Var19);
                                                            i0Var7.t0(objU311);
                                                        }
                                                        qVarB3 = androidx.compose.ui.layout.j1.b(qVarB3, (Function1) objU311);
                                                        z30 = false;
                                                        i0Var7.s(false);
                                                    } else {
                                                        z30 = false;
                                                        i0Var7.j0(-1025116159);
                                                        i0Var7.s(false);
                                                    }
                                                    androidx.compose.ui.q qVarThen5 = qVarThen4.then(qVarB3);
                                                    androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z30);
                                                    int iHashCode3 = Long.hashCode(i0Var7.T);
                                                    androidx.compose.runtime.internal.k kVarM3 = i0Var7.m();
                                                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var7, qVarThen5);
                                                    androidx.compose.ui.node.g.N0.getClass();
                                                    Function0 function18 = androidx.compose.ui.node.f.b;
                                                    i0Var7.n0();
                                                    if (i0Var7.S) {
                                                        i0Var7.l(function18);
                                                    } else {
                                                        i0Var7.w0();
                                                    }
                                                    androidx.compose.runtime.j.r(i0Var7, z0VarD3, androidx.compose.ui.node.f.f7797g);
                                                    androidx.compose.runtime.j.r(i0Var7, kVarM3, androidx.compose.ui.node.f.f7796f);
                                                    androidx.compose.runtime.j.r(i0Var7, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                                                    androidx.compose.runtime.j.q(i0Var7, androidx.compose.ui.node.f.f7801k);
                                                    androidx.compose.runtime.j.r(i0Var7, qVarD6, androidx.compose.ui.node.f.f7794d);
                                                    androidx.compose.runtime.j.a(in.swiggy.android.widget.compose.kit.z.f70004a.a((in.swiggy.android.widget.compose.kit.m0) h1Var110.getValue()), androidx.compose.runtime.internal.g.d(-465436253, new in.swiggy.android.accounts.components.ui.screen.a(zE4, qVar5, aVar4, k0Var9, yVarT, y2VarCollectAsStateWithLifecycle7), i0Var7), i0Var7, 56);
                                                    i0Var7.s(true);
                                                } else {
                                                    i0Var7.c0();
                                                }
                                                return Unit.f87273a;
                                            }
                                        }, true, -272371671));
                                        return Unit.f87273a;
                                    }
                                };
                                pbVar3 = pbVar5;
                                i0Var6.t0(obj7);
                            } else {
                                obj7 = objU36;
                                bVar13 = bVar14;
                                pbVar3 = pbVar5;
                            }
                            k0Var6 = k0Var7;
                            in.swiggy.android.widget.grid.rxcards.view.di.b.c(aVar2, qVarB, yVar2, c2VarC, hVar, null, null, false, eVarA, (Function1) obj7, i0Var6, 196656, 464);
                            i0Var6 = i0Var6;
                            i0Var6.s(true);
                            z22 = false;
                        }
                        i0Var6.s(z22);
                        if (z25) {
                            i0Var6.j0(196298293);
                            com.payu.crashlogger.e.e(k0Var6, i0Var6, 6);
                            i0Var6.s(z22);
                        } else if (zBooleanValue && bVar13.isEmpty()) {
                            i0Var6.j0(1790421707);
                            if (!Intrinsics.e(gaVar, ga.f34975a)) {
                                throw defpackage.w.y(196302871, i0Var6, false);
                            }
                            i0Var6.j0(196305557);
                            com.payu.crashlogger.e.e(k0Var6, i0Var6, 6);
                            i0Var6.s(false);
                            i0Var6.s(false);
                        } else {
                            if (r36 == 0 || !bVar13.isEmpty()) {
                                z23 = false;
                                i0Var6.j0(1713954751);
                            } else {
                                i0Var6.j0(196341644);
                                in.swiggy.android.dagger.e8 e8Var = pbVar3.G;
                                in.swiggy.android.mvvm.services.k kVar = e8Var.f39566a;
                                dagger.b bVar16 = e8Var.b;
                                if (r36 instanceof ca) {
                                    ubVar = new ub(in.swiggy.android.searchresults.i.error_no_results, kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_title), kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_message), kVar.getString(in.swiggy.android.commonsui.ui.n.retry));
                                } else if (r36 instanceof ea) {
                                    ubVar = new ub(in.swiggy.android.viewmodelfactoryutils.h.error_generic, kVar.getString(in.swiggy.android.compose.menu.c.menu_error_unsupported_title), kVar.getString(in.swiggy.android.compose.menu.c.menu_error_unsupported_message), null);
                                } else {
                                    if (!(r36 instanceof da)) {
                                        androidx.work.impl.model.p.j();
                                        return null;
                                    }
                                    in.swiggy.android.viewmodelfactoryutils.f fVar3 = new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.viewmodelfactoryutils.h.error_generic, null);
                                    in.swiggy.android.viewmodelfactoryutils.error.e eVar2 = new in.swiggy.android.viewmodelfactoryutils.error.e(fVar3, (Function0) null, "menu", 6);
                                    bVar16.injectMembers(eVar2);
                                    in.swiggy.android.tejas.commons.error.s sVar = r36.f34819a;
                                    in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar2, sVar == null ? new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30) : sVar, new in.swiggy.android.logging.error.a("menu", "", null), null, false, 12);
                                    String string = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_title);
                                    int i27 = fVar3.f68431f;
                                    String str15 = fVar3.f68432g;
                                    if (str15 != null) {
                                        if (StringsKt.T(str15)) {
                                            str15 = null;
                                        }
                                        if (str15 != null) {
                                            string = str15;
                                        }
                                    }
                                    String string2 = fVar3.f68433h;
                                    if (string2 == null) {
                                        string2 = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_message);
                                    }
                                    String string3 = fVar3.f68434i;
                                    if (string3 == null) {
                                        string3 = kVar.getString(in.swiggy.android.commonsui.ui.n.retry);
                                    } else {
                                        if (StringsKt.T(string3)) {
                                            string3 = null;
                                        }
                                        if (string3 == null) {
                                            string3 = kVar.getString(in.swiggy.android.commonsui.ui.n.retry);
                                        }
                                    }
                                    ubVar = new ub(i27, string, string2, string3);
                                }
                                boolean zI10 = i0Var6.i(pbVar3);
                                Object objU37 = i0Var6.U();
                                if (zI10 || objU37 == w0Var2) {
                                    pbVar4 = pbVar3;
                                    objU37 = new MenuComposeScreenKt$MenuWidgetList$15$1$2$1(0, pbVar4, pb.class, "retryFirstPage", "retryFirstPage()V", 0);
                                    i0Var6.t0(objU37);
                                } else {
                                    pbVar4 = pbVar3;
                                }
                                Function0 function15 = (Function0) ((kotlin.reflect.f) objU37);
                                boolean zI11 = i0Var6.i(pbVar4);
                                Object objU38 = i0Var6.U();
                                if (zI11 || objU38 == w0Var2) {
                                    objU38 = new MenuComposeScreenKt$MenuWidgetList$15$1$3$1(0, pbVar4, pb.class, "onBackPressed", "onBackPressed()V", 0);
                                    i0Var6.t0(objU38);
                                }
                                kc.f(faVar, ubVar, function15, (Function0) ((kotlin.reflect.f) objU38), k0Var6, i0Var6, 24576);
                                z23 = false;
                            }
                            i0Var6.s(z23);
                        }
                        if (!z27 || z26) {
                            z24 = false;
                            i0Var6.j0(1713954751);
                        } else {
                            i0Var6.j0(1792052152);
                            androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar2, androidx.compose.ui.b.b);
                            i0Var6.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var6.k(in.swiggy.android.dls.compose.theme.i0.b);
                            z24 = false;
                            i0Var6.s(false);
                            androidx.compose.material.pullrefresh.d.b(z25, gVarT, qVarA, 0L, wVar.I(), i0Var6, 64);
                        }
                        i0Var6.s(z24);
                        i0Var6.s(true);
                    } else {
                        i0Var6.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var5), i0Var5, 56);
            z7 = true;
            i9 = i10;
            function4 = function9;
            i0Var = i0Var5;
        } else {
            androidx.compose.runtime.i0 i0Var6 = i0Var2;
            i0Var6.c0();
            i9 = i6;
            function4 = function3;
            z7 = z2;
            i0Var = i0Var6;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.ta
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i4);
                    mb.e(pbVar, bVar, jVar, z, aVar, qVar, z7, z3, z4, z5, f2, i9, function4, function2, (androidx.compose.runtime.m) obj5, iT, iT2, i5);
                    return Unit.f87273a;
                }
            };
        }
    }
}
