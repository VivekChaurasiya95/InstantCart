package in.swiggy.android.feature.chatbubble.v2.ui;

import android.view.View;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.core.x0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.e;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.chatbubble.v2.ui.FloatyChatBubbleKt$FloatyChatBubble$1$1", f = "FloatyChatBubble.kt", l = {102, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, 109, 113, Ed448PrivateKeyParameters.SIGNATURE_SIZE, 115, ModuleDescriptor.MODULE_VERSION, 124, 125}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatyChatBubbleKt$FloatyChatBubble$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.animation.core.b f47929a;
    public androidx.compose.animation.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h1 f47930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f47932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f47933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f47934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f47935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f47936i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f47937j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f47938k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ y2 f47939l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h1 f47940m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatyChatBubbleKt$FloatyChatBubble$1$1(androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, String str, View view, y2 y2Var, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47935h = bVar;
        this.f47936i = bVar2;
        this.f47937j = str;
        this.f47938k = view;
        this.f47939l = y2Var;
        this.f47940m = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FloatyChatBubbleKt$FloatyChatBubble$1$1 floatyChatBubbleKt$FloatyChatBubble$1$1 = new FloatyChatBubbleKt$FloatyChatBubble$1$1(this.f47935h, this.f47936i, this.f47937j, this.f47938k, this.f47939l, this.f47940m, dVar);
        floatyChatBubbleKt$FloatyChatBubble$1$1.f47934g = obj;
        return floatyChatBubbleKt$FloatyChatBubble$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatyChatBubbleKt$FloatyChatBubble$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x011c  */
    /* JADX WARN: Code duplicated, block: B:67:0x016b  */
    /* JADX WARN: Code duplicated, block: B:68:0x016d  */
    /* JADX WARN: Code duplicated, block: B:71:0x019b  */
    /* JADX WARN: Code duplicated, block: B:72:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e6 A[Catch: all -> 0x022b, PHI: r0 r1 r2 r3 r4
  0x01e6: PHI (r0v37 boolean) = (r0v35 boolean), (r0v38 boolean) binds: [B:78:0x01e3, B:13:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x01e6: PHI (r1v23 int) = (r1v21 int), (r1v24 int) binds: [B:78:0x01e3, B:13:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x01e6: PHI (r2v26 androidx.compose.runtime.h1) = (r2v24 androidx.compose.runtime.h1), (r2v30 androidx.compose.runtime.h1) binds: [B:78:0x01e3, B:13:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x01e6: PHI (r3v22 androidx.compose.animation.core.b) = (r3v20 androidx.compose.animation.core.b), (r3v23 androidx.compose.animation.core.b) binds: [B:78:0x01e3, B:13:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x01e6: PHI (r4v15 androidx.compose.animation.core.b) = (r4v13 androidx.compose.animation.core.b), (r4v16 androidx.compose.animation.core.b) binds: [B:78:0x01e3, B:13:0x0045] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x022b, blocks: (B:7:0x0023, B:87:0x0226, B:88:0x0228, B:10:0x0036, B:84:0x0209, B:13:0x0045, B:80:0x01e6, B:16:0x0054, B:77:0x01ce, B:19:0x0063, B:73:0x019f, B:22:0x0076, B:69:0x0171, B:25:0x008a, B:65:0x014e, B:28:0x009a, B:53:0x011e, B:31:0x00ad, B:50:0x0102, B:34:0x00b8, B:44:0x00db, B:46:0x00df, B:57:0x0126, B:59:0x012d, B:37:0x00c4, B:39:0x00cc), top: B:94:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0207  */
    /* JADX WARN: Code duplicated, block: B:83:0x0208  */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0223, code lost:
    
        if (r2.f(r3, r17) == r7) goto L86;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        androidx.compose.animation.core.b bVar;
        androidx.compose.animation.core.b bVar2;
        h1 h1Var;
        int i2;
        int i3;
        boolean z2;
        androidx.compose.animation.core.b bVar3;
        int i4;
        Float f2;
        int i5;
        boolean z3;
        androidx.compose.animation.core.b bVar4;
        androidx.compose.animation.core.b bVar5;
        Float f3;
        w1 w1VarI;
        androidx.compose.animation.core.b bVar6;
        androidx.compose.animation.core.b bVar7;
        Float f4;
        x0 x0VarH;
        androidx.compose.animation.core.b bVar8;
        androidx.compose.animation.core.b bVar9;
        androidx.compose.animation.core.b bVar10;
        androidx.compose.animation.core.b bVar11;
        boolean z4;
        int i6;
        h1 h1Var2;
        Float f5;
        androidx.compose.animation.core.b bVar12;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z5 = true;
        try {
            switch (this.f47933f) {
                case 0:
                    l.b(obj);
                    View view = this.f47938k;
                    y2 y2Var = this.f47939l;
                    k kVar = Result.b;
                    in.swiggy.android.commonsFeature.floatingbubble.b bVar13 = (in.swiggy.android.commonsFeature.floatingbubble.b) y2Var.getValue();
                    z = bVar13 != null && bVar13.o > 0 && c.h(bVar13);
                    bVar = this.f47935h;
                    bVar2 = this.f47936i;
                    h1Var = this.f47940m;
                    if (bVar13 == null || !bVar13.f32070l) {
                        if (this.f47937j != null) {
                            in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                            if (!z) {
                                z5 = true;
                                i2 = 0;
                                h1Var.setValue(Boolean.TRUE);
                                in.swiggy.android.feature.chatbubble.v2.manager.b.f47914l = z5;
                                this.f47934g = null;
                                this.f47929a = bVar;
                                this.b = bVar2;
                                this.f47930c = h1Var;
                                this.f47931d = i2;
                                this.f47932e = z;
                                this.f47933f = 4;
                                if (n.l(450L, this) != coroutineSingletons) {
                                    i5 = i2;
                                    z3 = z;
                                    bVar4 = bVar2;
                                    bVar5 = bVar;
                                    f3 = new Float(1.0f);
                                    w1VarI = androidx.compose.animation.core.c.i(200, 0, null, 6);
                                    this.f47934g = null;
                                    this.f47929a = bVar5;
                                    this.b = bVar4;
                                    this.f47930c = h1Var;
                                    this.f47931d = i5;
                                    this.f47932e = z3;
                                    this.f47933f = 5;
                                    bVar6 = bVar5;
                                    if (androidx.compose.animation.core.b.c(bVar4, f3, w1VarI, null, null, this, 12) == coroutineSingletons) {
                                        bVar7 = bVar6;
                                        f4 = new Float(1.0f);
                                        x0VarH = androidx.compose.animation.core.c.h(0.5f, 200.0f, null, 4);
                                        this.f47934g = null;
                                        this.f47929a = bVar7;
                                        this.b = bVar4;
                                        this.f47930c = h1Var;
                                        this.f47931d = i5;
                                        this.f47932e = z3;
                                        this.f47933f = 6;
                                        bVar8 = bVar4;
                                        bVar9 = bVar7;
                                        if (androidx.compose.animation.core.b.c(bVar9, f4, x0VarH, null, null, this, 12) != coroutineSingletons) {
                                            bVar10 = bVar9;
                                            bVar11 = bVar8;
                                            z4 = z3;
                                            i6 = i5;
                                            h1Var2 = h1Var;
                                            this.f47934g = null;
                                            this.f47929a = bVar10;
                                            this.b = bVar11;
                                            this.f47930c = h1Var2;
                                            this.f47931d = i6;
                                            this.f47932e = z4;
                                            this.f47933f = 7;
                                            if (n.l(4200L, this) == coroutineSingletons) {
                                                h1Var2.setValue(Boolean.FALSE);
                                                f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                                this.f47934g = null;
                                                this.f47929a = bVar11;
                                                this.b = null;
                                                this.f47930c = null;
                                                this.f47931d = i6;
                                                this.f47932e = z4;
                                                this.f47933f = 8;
                                                if (bVar10.f(f5, this) != coroutineSingletons) {
                                                    bVar12 = bVar11;
                                                    Float f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                                    this.f47934g = null;
                                                    this.f47929a = null;
                                                    this.b = null;
                                                    this.f47930c = null;
                                                    this.f47931d = i6;
                                                    this.f47932e = z4;
                                                    this.f47933f = 9;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                in.swiggy.android.feature.chatbubble.v2.manager.b.f47914l = false;
                                this.f47934g = null;
                                this.f47929a = bVar;
                                this.b = bVar2;
                                this.f47930c = h1Var;
                                this.f47931d = 0;
                                this.f47932e = z;
                                this.f47933f = 3;
                                if (n.l(2040L, this) != coroutineSingletons) {
                                    i3 = 0;
                                    i2 = i3;
                                    h1Var.setValue(Boolean.TRUE);
                                    in.swiggy.android.feature.chatbubble.v2.manager.b.f47914l = z5;
                                    this.f47934g = null;
                                    this.f47929a = bVar;
                                    this.b = bVar2;
                                    this.f47930c = h1Var;
                                    this.f47931d = i2;
                                    this.f47932e = z;
                                    this.f47933f = 4;
                                    if (n.l(450L, this) != coroutineSingletons) {
                                        i5 = i2;
                                        z3 = z;
                                        bVar4 = bVar2;
                                        bVar5 = bVar;
                                        f3 = new Float(1.0f);
                                        w1VarI = androidx.compose.animation.core.c.i(200, 0, null, 6);
                                        this.f47934g = null;
                                        this.f47929a = bVar5;
                                        this.b = bVar4;
                                        this.f47930c = h1Var;
                                        this.f47931d = i5;
                                        this.f47932e = z3;
                                        this.f47933f = 5;
                                        bVar6 = bVar5;
                                        if (androidx.compose.animation.core.b.c(bVar4, f3, w1VarI, null, null, this, 12) == coroutineSingletons) {
                                            bVar7 = bVar6;
                                            f4 = new Float(1.0f);
                                            x0VarH = androidx.compose.animation.core.c.h(0.5f, 200.0f, null, 4);
                                            this.f47934g = null;
                                            this.f47929a = bVar7;
                                            this.b = bVar4;
                                            this.f47930c = h1Var;
                                            this.f47931d = i5;
                                            this.f47932e = z3;
                                            this.f47933f = 6;
                                            bVar8 = bVar4;
                                            bVar9 = bVar7;
                                            if (androidx.compose.animation.core.b.c(bVar9, f4, x0VarH, null, null, this, 12) != coroutineSingletons) {
                                                bVar10 = bVar9;
                                                bVar11 = bVar8;
                                                z4 = z3;
                                                i6 = i5;
                                                h1Var2 = h1Var;
                                                this.f47934g = null;
                                                this.f47929a = bVar10;
                                                this.b = bVar11;
                                                this.f47930c = h1Var2;
                                                this.f47931d = i6;
                                                this.f47932e = z4;
                                                this.f47933f = 7;
                                                if (n.l(4200L, this) == coroutineSingletons) {
                                                    h1Var2.setValue(Boolean.FALSE);
                                                    f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                                    this.f47934g = null;
                                                    this.f47929a = bVar11;
                                                    this.b = null;
                                                    this.f47930c = null;
                                                    this.f47931d = i6;
                                                    this.f47932e = z4;
                                                    this.f47933f = 8;
                                                    if (bVar10.f(f5, this) != coroutineSingletons) {
                                                        bVar12 = bVar11;
                                                        Float f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                                        this.f47934g = null;
                                                        this.f47929a = null;
                                                        this.b = null;
                                                        this.f47930c = null;
                                                        this.f47931d = i6;
                                                        this.f47932e = z4;
                                                        this.f47933f = 9;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        k kVar2 = Result.b;
                        return Unit.f87273a;
                    }
                    h1Var.setValue(Boolean.FALSE);
                    Float f8 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f47934g = null;
                    this.f47929a = bVar2;
                    this.b = null;
                    this.f47930c = null;
                    this.f47931d = 0;
                    this.f47932e = z;
                    this.f47933f = 1;
                    if (bVar.f(f8, this) != coroutineSingletons) {
                        z2 = z;
                        bVar3 = bVar2;
                        i4 = 0;
                        f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        this.f47934g = null;
                        this.f47929a = null;
                        this.b = null;
                        this.f47930c = null;
                        this.f47931d = i4;
                        this.f47932e = z2;
                        this.f47933f = 2;
                        if (bVar3.f(f2, this) == coroutineSingletons) {
                        }
                        in.swiggy.android.feature.chatbubble.v2.manager.b.f47914l = false;
                        k kVar3 = Result.b;
                        return Unit.f87273a;
                    }
                    return coroutineSingletons;
                case 1:
                    z2 = this.f47932e;
                    i4 = this.f47931d;
                    bVar3 = this.f47929a;
                    l.b(obj);
                    f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f47934g = null;
                    this.f47929a = null;
                    this.b = null;
                    this.f47930c = null;
                    this.f47931d = i4;
                    this.f47932e = z2;
                    this.f47933f = 2;
                    if (bVar3.f(f2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    in.swiggy.android.feature.chatbubble.v2.manager.b.f47914l = false;
                    k kVar4 = Result.b;
                    return Unit.f87273a;
                case 2:
                    l.b(obj);
                    in.swiggy.android.feature.chatbubble.v2.manager.b.f47914l = false;
                    k kVar5 = Result.b;
                    return Unit.f87273a;
                case 3:
                    boolean z6 = this.f47932e;
                    i3 = this.f47931d;
                    h1 h1Var3 = this.f47930c;
                    bVar2 = this.b;
                    bVar = this.f47929a;
                    l.b(obj);
                    h1Var = h1Var3;
                    z = z6;
                    i2 = i3;
                    h1Var.setValue(Boolean.TRUE);
                    in.swiggy.android.feature.chatbubble.v2.manager.b.f47914l = z5;
                    this.f47934g = null;
                    this.f47929a = bVar;
                    this.b = bVar2;
                    this.f47930c = h1Var;
                    this.f47931d = i2;
                    this.f47932e = z;
                    this.f47933f = 4;
                    if (n.l(450L, this) != coroutineSingletons) {
                        i5 = i2;
                        z3 = z;
                        bVar4 = bVar2;
                        bVar5 = bVar;
                        f3 = new Float(1.0f);
                        w1VarI = androidx.compose.animation.core.c.i(200, 0, null, 6);
                        this.f47934g = null;
                        this.f47929a = bVar5;
                        this.b = bVar4;
                        this.f47930c = h1Var;
                        this.f47931d = i5;
                        this.f47932e = z3;
                        this.f47933f = 5;
                        bVar6 = bVar5;
                        if (androidx.compose.animation.core.b.c(bVar4, f3, w1VarI, null, null, this, 12) == coroutineSingletons) {
                            bVar7 = bVar6;
                            f4 = new Float(1.0f);
                            x0VarH = androidx.compose.animation.core.c.h(0.5f, 200.0f, null, 4);
                            this.f47934g = null;
                            this.f47929a = bVar7;
                            this.b = bVar4;
                            this.f47930c = h1Var;
                            this.f47931d = i5;
                            this.f47932e = z3;
                            this.f47933f = 6;
                            bVar8 = bVar4;
                            bVar9 = bVar7;
                            if (androidx.compose.animation.core.b.c(bVar9, f4, x0VarH, null, null, this, 12) != coroutineSingletons) {
                                bVar10 = bVar9;
                                bVar11 = bVar8;
                                z4 = z3;
                                i6 = i5;
                                h1Var2 = h1Var;
                                this.f47934g = null;
                                this.f47929a = bVar10;
                                this.b = bVar11;
                                this.f47930c = h1Var2;
                                this.f47931d = i6;
                                this.f47932e = z4;
                                this.f47933f = 7;
                                if (n.l(4200L, this) == coroutineSingletons) {
                                    h1Var2.setValue(Boolean.FALSE);
                                    f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    this.f47934g = null;
                                    this.f47929a = bVar11;
                                    this.b = null;
                                    this.f47930c = null;
                                    this.f47931d = i6;
                                    this.f47932e = z4;
                                    this.f47933f = 8;
                                    if (bVar10.f(f5, this) != coroutineSingletons) {
                                        bVar12 = bVar11;
                                        Float f9 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        this.f47934g = null;
                                        this.f47929a = null;
                                        this.b = null;
                                        this.f47930c = null;
                                        this.f47931d = i6;
                                        this.f47932e = z4;
                                        this.f47933f = 9;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 4:
                    boolean z7 = this.f47932e;
                    int i7 = this.f47931d;
                    h1 h1Var4 = this.f47930c;
                    androidx.compose.animation.core.b bVar14 = this.b;
                    androidx.compose.animation.core.b bVar15 = this.f47929a;
                    l.b(obj);
                    z3 = z7;
                    i5 = i7;
                    h1Var = h1Var4;
                    bVar4 = bVar14;
                    bVar5 = bVar15;
                    f3 = new Float(1.0f);
                    w1VarI = androidx.compose.animation.core.c.i(200, 0, null, 6);
                    this.f47934g = null;
                    this.f47929a = bVar5;
                    this.b = bVar4;
                    this.f47930c = h1Var;
                    this.f47931d = i5;
                    this.f47932e = z3;
                    this.f47933f = 5;
                    bVar6 = bVar5;
                    if (androidx.compose.animation.core.b.c(bVar4, f3, w1VarI, null, null, this, 12) == coroutineSingletons) {
                        bVar7 = bVar6;
                        f4 = new Float(1.0f);
                        x0VarH = androidx.compose.animation.core.c.h(0.5f, 200.0f, null, 4);
                        this.f47934g = null;
                        this.f47929a = bVar7;
                        this.b = bVar4;
                        this.f47930c = h1Var;
                        this.f47931d = i5;
                        this.f47932e = z3;
                        this.f47933f = 6;
                        bVar8 = bVar4;
                        bVar9 = bVar7;
                        if (androidx.compose.animation.core.b.c(bVar9, f4, x0VarH, null, null, this, 12) != coroutineSingletons) {
                            bVar10 = bVar9;
                            bVar11 = bVar8;
                            z4 = z3;
                            i6 = i5;
                            h1Var2 = h1Var;
                            this.f47934g = null;
                            this.f47929a = bVar10;
                            this.b = bVar11;
                            this.f47930c = h1Var2;
                            this.f47931d = i6;
                            this.f47932e = z4;
                            this.f47933f = 7;
                            if (n.l(4200L, this) == coroutineSingletons) {
                                h1Var2.setValue(Boolean.FALSE);
                                f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                this.f47934g = null;
                                this.f47929a = bVar11;
                                this.b = null;
                                this.f47930c = null;
                                this.f47931d = i6;
                                this.f47932e = z4;
                                this.f47933f = 8;
                                if (bVar10.f(f5, this) != coroutineSingletons) {
                                    bVar12 = bVar11;
                                    Float f10 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    this.f47934g = null;
                                    this.f47929a = null;
                                    this.b = null;
                                    this.f47930c = null;
                                    this.f47931d = i6;
                                    this.f47932e = z4;
                                    this.f47933f = 9;
                                    break;
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 5:
                    boolean z8 = this.f47932e;
                    int i8 = this.f47931d;
                    h1 h1Var5 = this.f47930c;
                    androidx.compose.animation.core.b bVar16 = this.b;
                    bVar7 = this.f47929a;
                    l.b(obj);
                    z3 = z8;
                    i5 = i8;
                    h1Var = h1Var5;
                    bVar4 = bVar16;
                    f4 = new Float(1.0f);
                    x0VarH = androidx.compose.animation.core.c.h(0.5f, 200.0f, null, 4);
                    this.f47934g = null;
                    this.f47929a = bVar7;
                    this.b = bVar4;
                    this.f47930c = h1Var;
                    this.f47931d = i5;
                    this.f47932e = z3;
                    this.f47933f = 6;
                    bVar8 = bVar4;
                    bVar9 = bVar7;
                    if (androidx.compose.animation.core.b.c(bVar9, f4, x0VarH, null, null, this, 12) != coroutineSingletons) {
                        bVar10 = bVar9;
                        bVar11 = bVar8;
                        z4 = z3;
                        i6 = i5;
                        h1Var2 = h1Var;
                        this.f47934g = null;
                        this.f47929a = bVar10;
                        this.b = bVar11;
                        this.f47930c = h1Var2;
                        this.f47931d = i6;
                        this.f47932e = z4;
                        this.f47933f = 7;
                        if (n.l(4200L, this) == coroutineSingletons) {
                            h1Var2.setValue(Boolean.FALSE);
                            f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            this.f47934g = null;
                            this.f47929a = bVar11;
                            this.b = null;
                            this.f47930c = null;
                            this.f47931d = i6;
                            this.f47932e = z4;
                            this.f47933f = 8;
                            if (bVar10.f(f5, this) != coroutineSingletons) {
                                bVar12 = bVar11;
                                Float f11 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                this.f47934g = null;
                                this.f47929a = null;
                                this.b = null;
                                this.f47930c = null;
                                this.f47931d = i6;
                                this.f47932e = z4;
                                this.f47933f = 9;
                                break;
                            }
                        }
                    }
                    return coroutineSingletons;
                case 6:
                    z4 = this.f47932e;
                    i6 = this.f47931d;
                    h1Var2 = this.f47930c;
                    bVar11 = this.b;
                    bVar10 = this.f47929a;
                    l.b(obj);
                    this.f47934g = null;
                    this.f47929a = bVar10;
                    this.b = bVar11;
                    this.f47930c = h1Var2;
                    this.f47931d = i6;
                    this.f47932e = z4;
                    this.f47933f = 7;
                    if (n.l(4200L, this) == coroutineSingletons) {
                        h1Var2.setValue(Boolean.FALSE);
                        f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        this.f47934g = null;
                        this.f47929a = bVar11;
                        this.b = null;
                        this.f47930c = null;
                        this.f47931d = i6;
                        this.f47932e = z4;
                        this.f47933f = 8;
                        if (bVar10.f(f5, this) != coroutineSingletons) {
                            bVar12 = bVar11;
                            Float f12 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            this.f47934g = null;
                            this.f47929a = null;
                            this.b = null;
                            this.f47930c = null;
                            this.f47931d = i6;
                            this.f47932e = z4;
                            this.f47933f = 9;
                            break;
                        }
                    }
                    return coroutineSingletons;
                case 7:
                    z4 = this.f47932e;
                    i6 = this.f47931d;
                    h1Var2 = this.f47930c;
                    bVar11 = this.b;
                    bVar10 = this.f47929a;
                    l.b(obj);
                    h1Var2.setValue(Boolean.FALSE);
                    f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f47934g = null;
                    this.f47929a = bVar11;
                    this.b = null;
                    this.f47930c = null;
                    this.f47931d = i6;
                    this.f47932e = z4;
                    this.f47933f = 8;
                    if (bVar10.f(f5, this) != coroutineSingletons) {
                        bVar12 = bVar11;
                        Float f13 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        this.f47934g = null;
                        this.f47929a = null;
                        this.b = null;
                        this.f47930c = null;
                        this.f47931d = i6;
                        this.f47932e = z4;
                        this.f47933f = 9;
                        break;
                    }
                    return coroutineSingletons;
                case 8:
                    z4 = this.f47932e;
                    i6 = this.f47931d;
                    bVar12 = this.f47929a;
                    l.b(obj);
                    Float f14 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f47934g = null;
                    this.f47929a = null;
                    this.b = null;
                    this.f47930c = null;
                    this.f47931d = i6;
                    this.f47932e = z4;
                    this.f47933f = 9;
                    break;
                case 9:
                    l.b(obj);
                    in.swiggy.android.feature.chatbubble.v2.manager.b.f47914l = false;
                    k kVar6 = Result.b;
                    return Unit.f87273a;
                default:
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th) {
            k kVar7 = Result.b;
            new Result.Failure(th);
        }
    }
}
