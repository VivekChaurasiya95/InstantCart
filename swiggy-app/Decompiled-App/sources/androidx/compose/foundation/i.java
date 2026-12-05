package androidx.compose.foundation;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.s2;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import coil3.request.NullRequestDataException;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3490a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3492d;

    public /* synthetic */ i(androidx.compose.foundation.gestures.i iVar, androidx.compose.foundation.gestures.r1 r1Var, kotlinx.coroutines.g1 g1Var, androidx.compose.foundation.gestures.i1 i1Var) {
        this.f3490a = 1;
        this.b = iVar;
        this.f3491c = g1Var;
        this.f3492d = i1Var;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x0764  */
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SurfaceTexture surfaceTexture;
        androidx.compose.ui.text.f fVar;
        androidx.work.impl.model.c cVar;
        boolean z;
        boolean z2;
        Uri data;
        int i2 = this.f3490a;
        int i3 = 6;
        int i4 = 16;
        String str = "";
        int i5 = 2;
        Matrix matrix = null;
        androidx.compose.ui.text.input.y yVar = null;
        yVar = null;
        androidx.compose.ui.text.input.y yVar2 = null;
        boolean z3 = true;
        z = true;
        boolean z4 = true;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        Object obj2 = this.f3492d;
        Object obj3 = this.f3491c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                g gVar = (g) obj4;
                Function1 function1 = (Function1) obj3;
                float[] fArr = (float[]) obj2;
                TextureView textureView = (TextureView) obj;
                if (!androidx.compose.ui.unit.m.b(0L, 0L) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                    surfaceTexture.setDefaultBufferSize(0, 0);
                }
                gVar.getClass();
                if (textureView.getSurfaceTextureListener() != gVar) {
                    function1.invoke(gVar);
                    textureView.setSurfaceTextureListener(gVar);
                }
                textureView.setOpaque(true);
                if (fArr != null) {
                    matrix = gVar.f3040f;
                    androidx.compose.ui.graphics.i0.m(matrix, fArr);
                }
                textureView.setTransform(matrix);
                return Unit.f87273a;
            case 1:
                androidx.compose.foundation.gestures.i iVar = (androidx.compose.foundation.gestures.i) obj4;
                kotlinx.coroutines.g1 g1Var = (kotlinx.coroutines.g1) obj3;
                androidx.compose.foundation.gestures.i1 i1Var = (androidx.compose.foundation.gestures.i1) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                float f2 = iVar.q ? 1.0f : -1.0f;
                androidx.compose.foundation.gestures.j1 j1Var = iVar.p;
                long jE = j1Var.e(j1Var.h(f2 * fFloatValue));
                androidx.compose.foundation.gestures.j1 j1Var2 = i1Var.f3361a;
                float fG = j1Var.g(j1Var.e(j1Var2.c(j1Var2.f3383k, jE, 1))) * f2;
                if (Math.abs(fG) < Math.abs(fFloatValue)) {
                    g1Var.e(kotlinx.coroutines.f.a("Scroll animation cancelled because scroll was not consumed (" + fG + " < " + fFloatValue + ')', null));
                }
                return Unit.f87273a;
            case 2:
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj4;
                androidx.compose.animation.core.h hVar = (androidx.compose.animation.core.h) obj;
                float fFloatValue2 = ((Number) ((w2) hVar.f2547e).getValue()).floatValue() - ref$FloatRef.f87426a;
                float fA = ((androidx.compose.foundation.gestures.h1) obj3).a(fFloatValue2);
                ref$FloatRef.f87426a = ((Number) ((w2) hVar.f2547e).getValue()).floatValue();
                ((Ref$FloatRef) obj2).f87426a = ((Number) hVar.b()).floatValue();
                if (Math.abs(fFloatValue2 - fA) > 0.5f) {
                    hVar.a();
                }
                return Unit.f87273a;
            case 3:
                Function1 function2 = (Function1) obj3;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj2;
                androidx.compose.ui.text.input.y yVar3 = (androidx.compose.ui.text.input.y) obj;
                ((androidx.compose.runtime.h1) obj4).setValue(yVar3);
                boolean zE = Intrinsics.e((String) h1Var.getValue(), yVar3.f8540a.b);
                androidx.compose.ui.text.h hVar2 = yVar3.f8540a;
                h1Var.setValue(hVar2.b);
                if (!zE) {
                    function2.invoke(hVar2.b);
                }
                return Unit.f87273a;
            case 4:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj4;
                androidx.compose.ui.text.f fVar2 = (androidx.compose.ui.text.f) obj3;
                androidx.compose.ui.text.s0 s0Var = (androidx.compose.ui.text.s0) obj2;
                androidx.compose.ui.text.f fVar3 = (androidx.compose.ui.text.f) obj;
                if (ref$BooleanRef.f87424a) {
                    Object obj5 = fVar3.f8400a;
                    int i6 = fVar3.f8401c;
                    int i7 = fVar3.b;
                    if ((obj5 instanceof androidx.compose.ui.text.s0) && i7 == fVar2.b && i6 == fVar2.f8401c) {
                        if (s0Var == null) {
                            s0Var = new androidx.compose.ui.text.s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
                        }
                        fVar = new androidx.compose.ui.text.f(s0Var, i7, i6);
                    } else {
                        fVar = fVar3;
                    }
                } else {
                    fVar = fVar3;
                }
                ref$BooleanRef.f87424a = fVar2.equals(fVar3);
                return fVar;
            case 5:
                androidx.compose.foundation.text.w1 w1Var = (androidx.compose.foundation.text.w1) obj3;
                Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) obj2;
                androidx.compose.foundation.text.selection.l0 l0Var = (androidx.compose.foundation.text.selection.l0) obj;
                switch (androidx.compose.foundation.text.v1.f5260a[((KeyCommand) obj4).ordinal()]) {
                    case 1:
                        w1Var.b.d(false);
                        break;
                    case 2:
                        w1Var.b.q();
                        break;
                    case 3:
                        w1Var.b.f();
                        break;
                    case 4:
                        l0Var.f5176e.f5128a = null;
                        if (l0Var.f5178g.b.length() > 0) {
                            if (androidx.compose.ui.text.a1.c(l0Var.f5177f)) {
                                l0Var.o();
                            } else {
                                boolean zJ = l0Var.j();
                                long j2 = l0Var.f5177f;
                                if (zJ) {
                                    int iF = androidx.compose.ui.text.a1.f(j2);
                                    l0Var.E(iF, iF);
                                } else {
                                    int iE = androidx.compose.ui.text.a1.e(j2);
                                    l0Var.E(iE, iE);
                                }
                            }
                        }
                        break;
                    case 5:
                        l0Var.f5176e.f5128a = null;
                        if (l0Var.f5178g.b.length() > 0) {
                            if (androidx.compose.ui.text.a1.c(l0Var.f5177f)) {
                                l0Var.t();
                            } else {
                                boolean zJ2 = l0Var.j();
                                long j3 = l0Var.f5177f;
                                if (zJ2) {
                                    int iE2 = androidx.compose.ui.text.a1.e(j3);
                                    l0Var.E(iE2, iE2);
                                } else {
                                    int iF2 = androidx.compose.ui.text.a1.f(j3);
                                    l0Var.E(iF2, iF2);
                                }
                            }
                        }
                        break;
                    case 6:
                        l0Var.p();
                        break;
                    case 7:
                        l0Var.u();
                        break;
                    case 8:
                        l0Var.s();
                        break;
                    case 9:
                        l0Var.q();
                        break;
                    case 10:
                        l0Var.B();
                        break;
                    case 11:
                        l0Var.m();
                        break;
                    case 12:
                        l0Var.C();
                        break;
                    case 13:
                        l0Var.n();
                        break;
                    case 14:
                        l0Var.A();
                        break;
                    case 15:
                        l0Var.x();
                        break;
                    case 16:
                        l0Var.y();
                        break;
                    case 17:
                        l0Var.z();
                        break;
                    case 18:
                        l0Var.w();
                        break;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        l0Var.v();
                        break;
                    case 20:
                        List listA = l0Var.a(new androidx.compose.foundation.lazy.grid.o(11));
                        if (listA != null) {
                            w1Var.a(listA);
                        }
                        break;
                    case 21:
                        List listA2 = l0Var.a(new androidx.compose.foundation.lazy.grid.o(12));
                        if (listA2 != null) {
                            w1Var.a(listA2);
                        }
                        break;
                    case 22:
                        List listA3 = l0Var.a(new androidx.compose.foundation.lazy.grid.o(13));
                        if (listA3 != null) {
                            w1Var.a(listA3);
                        }
                        break;
                    case 23:
                        List listA4 = l0Var.a(new androidx.compose.foundation.lazy.grid.o(14));
                        if (listA4 != null) {
                            w1Var.a(listA4);
                        }
                        break;
                    case 24:
                        List listA5 = l0Var.a(new androidx.compose.foundation.lazy.grid.o(15));
                        if (listA5 != null) {
                            w1Var.a(listA5);
                        }
                        break;
                    case 25:
                        List listA6 = l0Var.a(new androidx.compose.foundation.lazy.grid.o(i4));
                        if (listA6 != null) {
                            w1Var.a(listA6);
                        }
                        break;
                    case 26:
                        if (w1Var.f5266e) {
                            ref$BooleanRef2.f87424a = w1Var.f5263a.x.b.r.b(w1Var.f5273l);
                        } else {
                            w1Var.a(kotlin.collections.z.c(new androidx.compose.ui.text.input.a("\n", 1)));
                        }
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        if (w1Var.f5266e) {
                            ref$BooleanRef2.f87424a = false;
                        } else {
                            w1Var.a(kotlin.collections.z.c(new androidx.compose.ui.text.input.a("\t", 1)));
                        }
                        break;
                    case 28:
                        l0Var.f5176e.f5128a = null;
                        androidx.compose.ui.text.h hVar3 = l0Var.f5178g;
                        if (hVar3.b.length() > 0) {
                            l0Var.E(0, hVar3.b.length());
                        }
                        break;
                    case 29:
                        l0Var.o();
                        l0Var.D();
                        break;
                    case 30:
                        l0Var.t();
                        l0Var.D();
                        break;
                    case 31:
                        l0Var.p();
                        l0Var.D();
                        break;
                    case 32:
                        l0Var.u();
                        l0Var.D();
                        break;
                    case 33:
                        l0Var.s();
                        l0Var.D();
                        break;
                    case 34:
                        l0Var.q();
                        l0Var.D();
                        break;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        l0Var.A();
                        l0Var.D();
                        break;
                    case 36:
                        l0Var.x();
                        l0Var.D();
                        break;
                    case 37:
                        l0Var.y();
                        l0Var.D();
                        break;
                    case 38:
                        l0Var.z();
                        l0Var.D();
                        break;
                    case 39:
                        l0Var.B();
                        l0Var.D();
                        break;
                    case 40:
                        l0Var.m();
                        l0Var.D();
                        break;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        l0Var.C();
                        l0Var.D();
                        break;
                    case 42:
                        l0Var.n();
                        l0Var.D();
                        break;
                    case 43:
                        l0Var.w();
                        l0Var.D();
                        break;
                    case 44:
                        l0Var.v();
                        l0Var.D();
                        break;
                    case 45:
                        l0Var.f5176e.f5128a = null;
                        if (l0Var.f5178g.b.length() > 0) {
                            long j4 = l0Var.f5177f;
                            int i8 = androidx.compose.ui.text.a1.f8308c;
                            int i9 = (int) (j4 & 4294967295L);
                            l0Var.E(i9, i9);
                        }
                        break;
                    case 46:
                        s2 s2Var = w1Var.f5269h;
                        if (s2Var != null) {
                            s2Var.a(l0Var.i());
                        }
                        s2 s2Var2 = w1Var.f5269h;
                        if (s2Var2 != null) {
                            androidx.work.impl.model.c cVar2 = s2Var2.f5039a;
                            if (cVar2 != null && (cVar = (androidx.work.impl.model.c) cVar2.f12620a) != null) {
                                s2Var2.f5039a = cVar;
                                s2Var2.f5040c -= ((androidx.compose.ui.text.input.y) cVar2.b).f8540a.b.length();
                                s2Var2.b = new androidx.work.impl.model.c(s2Var2.b, (androidx.compose.ui.text.input.y) cVar2.b);
                                yVar2 = (androidx.compose.ui.text.input.y) cVar.b;
                            }
                            if (yVar2 != null) {
                                w1Var.f5272k.invoke(yVar2);
                            }
                        }
                        break;
                    case 47:
                        s2 s2Var3 = w1Var.f5269h;
                        if (s2Var3 != null) {
                            androidx.work.impl.model.c cVar3 = s2Var3.b;
                            if (cVar3 != null) {
                                s2Var3.b = (androidx.work.impl.model.c) cVar3.f12620a;
                                androidx.compose.ui.text.input.y yVar4 = (androidx.compose.ui.text.input.y) cVar3.b;
                                s2Var3.f5039a = new androidx.work.impl.model.c(s2Var3.f5039a, yVar4);
                                s2Var3.f5040c = yVar4.f8540a.b.length() + s2Var3.f5040c;
                                yVar = (androidx.compose.ui.text.input.y) cVar3.b;
                            }
                            if (yVar != null) {
                                w1Var.f5272k.invoke(yVar);
                            }
                        }
                        break;
                    case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    case 49:
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return null;
                }
                return Unit.f87273a;
            case 6:
                Context context = (Context) obj3;
                androidx.compose.foundation.text.contextmenu.data.g gVar2 = (androidx.compose.foundation.text.contextmenu.data.g) obj2;
                androidx.compose.foundation.contextmenu.g gVar3 = (androidx.compose.foundation.contextmenu.g) obj;
                List list = ((androidx.compose.foundation.text.contextmenu.data.c) obj4).f4586a;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    androidx.compose.foundation.text.contextmenu.data.b bVar = (androidx.compose.foundation.text.contextmenu.data.b) list.get(i10);
                    if (bVar instanceof androidx.compose.foundation.text.contextmenu.data.d) {
                        androidx.compose.foundation.text.contextmenu.data.d dVar = (androidx.compose.foundation.text.contextmenu.data.d) bVar;
                        androidx.compose.foundation.contextmenu.g.b(gVar3, new androidx.compose.animation.core.g0(dVar, 5), dVar.f4587c == 0 ? null : new androidx.compose.runtime.internal.f(new androidx.compose.foundation.text.contextmenu.internal.n(dVar, z5 ? 1 : 0), true, -1930700965), new androidx.compose.foundation.text.contextmenu.internal.d(i5, dVar, gVar2), 6);
                    } else if (bVar instanceof androidx.compose.foundation.text.contextmenu.data.h) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            androidx.compose.foundation.text.contextmenu.internal.x.f(gVar3, context, (androidx.compose.foundation.text.contextmenu.data.h) bVar);
                        }
                    } else if (bVar instanceof androidx.compose.foundation.text.contextmenu.data.f) {
                        gVar3.f2991a.add(androidx.compose.foundation.contextmenu.c.b);
                    }
                }
                return Unit.f87273a;
            case 7:
                LiveData liveData = (LiveData) obj4;
                androidx.compose.runtime.livedata.a aVar = new androidx.compose.runtime.livedata.a((androidx.compose.runtime.h1) obj2, 0);
                liveData.observe((LifecycleOwner) obj3, aVar);
                return new androidx.activity.compose.l(i3, liveData, aVar);
            case 8:
                androidx.compose.runtime.saveable.d dVar2 = (androidx.compose.runtime.saveable.d) obj4;
                androidx.compose.runtime.saveable.i iVar2 = (androidx.compose.runtime.saveable.i) obj2;
                androidx.collection.p0 p0Var = dVar2.b;
                if (p0Var.b(obj3)) {
                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.m(obj3, "Key ", " was used multiple times "));
                    return null;
                }
                dVar2.f6677a.remove(obj3);
                p0Var.m(obj3, iVar2);
                return new androidx.compose.animation.e(z3 ? 1 : 0, dVar2, obj3, iVar2);
            case 9:
                return Transformations.switchMap$lambda$0((Function1) obj3, (Ref$ObjectRef) obj4, (MediatorLiveData) obj2, obj);
            case 10:
                return LifecycleEffectKt.LifecycleEventEffect$lambda$1$0((LifecycleOwner) obj4, (Lifecycle.Event) obj3, (androidx.compose.runtime.h1) obj2, (androidx.compose.runtime.d0) obj);
            case 11:
                return LifecycleEffectKt.LifecycleStartEffectImpl$lambda$0$0((LifecycleOwner) obj4, (LifecycleStartStopEffectScope) obj2, (Function1) obj3, (androidx.compose.runtime.d0) obj);
            case 12:
                return LifecycleEffectKt.LifecycleResumeEffectImpl$lambda$0$0((LifecycleOwner) obj4, (LifecycleResumePauseEffectScope) obj2, (Function1) obj3, (androidx.compose.runtime.d0) obj);
            case 13:
                androidx.navigationevent.compose.f fVar4 = (androidx.navigationevent.compose.f) obj4;
                androidx.navigationevent.compose.a aVar2 = (androidx.navigationevent.compose.a) obj3;
                androidx.navigationevent.c cVar4 = (androidx.navigationevent.c) obj2;
                if (fVar4.f11248e == null) {
                    fVar4.f11248e = aVar2;
                    androidx.navigationevent.c.a(cVar4, aVar2);
                    return new androidx.activity.compose.l(7, aVar2, fVar4);
                }
                throw new IllegalArgumentException(("NavigationEventState '" + fVar4 + "' is already registered with a NavigationEventHandler '" + aVar2 + "'.").toString());
            case 14:
                androidx.compose.ui.graphics.painter.c cVar5 = (androidx.compose.ui.graphics.painter.c) obj4;
                androidx.compose.ui.graphics.painter.c cVar6 = (androidx.compose.ui.graphics.painter.c) obj3;
                androidx.compose.ui.graphics.painter.c cVar7 = (androidx.compose.ui.graphics.painter.c) obj2;
                coil3.compose.h hVar4 = (coil3.compose.h) obj;
                if (hVar4 instanceof coil3.compose.f) {
                    return cVar5 != null ? new coil3.compose.f(cVar5) : (coil3.compose.f) hVar4;
                }
                if (!(hVar4 instanceof coil3.compose.e)) {
                    return hVar4;
                }
                coil3.compose.e eVar = (coil3.compose.e) hVar4;
                coil3.request.b bVar2 = eVar.b;
                if (bVar2.f13774c instanceof NullRequestDataException) {
                    return cVar6 != null ? new coil3.compose.e(cVar6, bVar2) : eVar;
                }
                return cVar7 != null ? new coil3.compose.e(cVar7, bVar2) : eVar;
            case 15:
                Function1 function3 = (Function1) obj3;
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) obj2;
                String str2 = (String) obj;
                str2.getClass();
                if (str2.length() < ((in.swiggy.address.formV2.statemanagers.common.a) obj4).f27961a.length()) {
                    z2 = true;
                } else {
                    int length = str2.length();
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(str2.charAt(i11));
                            if (Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.EMOTICONS) || Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.HIGH_SURROGATES)) {
                                z = true;
                            } else {
                                i11++;
                            }
                        } else {
                            z = false;
                        }
                    }
                    z2 = !z;
                }
                if (((Boolean) h1Var2.getValue()).booleanValue() && z2) {
                    function3.invoke(str2);
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 16:
                Context context2 = (Context) obj4;
                Function1 function4 = (Function1) obj3;
                Function1 function5 = (Function1) obj2;
                ActivityResult activityResult = (ActivityResult) obj;
                activityResult.getClass();
                Intent intent = activityResult.b;
                if (intent == null || (data = intent.getData()) == null) {
                    return Unit.f87273a;
                }
                Cursor cursorQuery = context2.getContentResolver().query(data, new String[]{"data1", "display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(0);
                            if (string != null) {
                                str = string;
                            }
                            StringBuilder sb = new StringBuilder();
                            int length2 = str.length();
                            for (int i12 = 0; i12 < length2; i12++) {
                                char cCharAt = str.charAt(i12);
                                if (Character.isDigit(cCharAt)) {
                                    sb.append(cCharAt);
                                }
                            }
                            String strJ = kotlin.text.b0.J(10, sb.toString());
                            if (strJ.length() > 0) {
                                function4.invoke(strJ);
                            }
                            String string2 = cursorQuery.getString(1);
                            if (string2 != null) {
                                String str3 = StringsKt.T(string2) ? null : string2;
                                if (str3 != null) {
                                    function5.invoke(str3);
                                }
                            }
                        }
                        cursorQuery.close();
                        break;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            com.facebook.appevents.c.j(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
                return Unit.f87273a;
            case 17:
                androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) obj3;
                androidx.compose.runtime.h1 h1Var4 = (androidx.compose.runtime.h1) obj2;
                if (((Boolean) ((androidx.compose.runtime.h1) obj4).getValue()).booleanValue() && ((Boolean) ((Function0) h1Var3.getValue()).invoke()).booleanValue()) {
                    ((Function0) h1Var4.getValue()).invoke();
                }
                return Unit.f87273a;
            case 18:
                in.swiggy.android.compose.search.result.overlays.o oVar = (in.swiggy.android.compose.search.result.overlays.o) obj4;
                String str4 = (String) obj3;
                androidx.compose.runtime.h1 h1Var5 = (androidx.compose.runtime.h1) obj2;
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                if (oVar.f37097e) {
                    androidx.compose.ui.semantics.y.h(b0Var, oVar.f37094a);
                    androidx.compose.ui.semantics.y.e(b0Var, str4, new androidx.compose.foundation.lazy.o(18, h1Var5));
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.compose.search.result.overlays.q0 q0Var = (in.swiggy.android.compose.search.result.overlays.q0) obj4;
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                b0Var2.getClass();
                androidx.compose.ui.semantics.y.h(b0Var2, q0Var.f37123c);
                androidx.compose.ui.semantics.y.l(b0Var2, 0);
                androidx.compose.ui.semantics.y.e(b0Var2, q0Var.f37124d, new in.swiggy.android.compose.search.result.overlays.w((androidx.compose.runtime.h1) obj3, (androidx.compose.runtime.h1) obj2, 2));
                return Unit.f87273a;
            case 20:
                in.swiggy.android.dls.imageloading.c cVar8 = (in.swiggy.android.dls.imageloading.c) obj4;
                String str5 = (String) obj3;
                androidx.compose.runtime.h1 h1Var6 = (androidx.compose.runtime.h1) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
                if (cVar8 != null) {
                    cVar8.R(str5, new in.swiggy.android.mndutils.n(ref$BooleanRef3, h1Var6, z6 ? 1 : 0, i4));
                }
                return new in.swiggy.android.compose.search.result.filters.r0(ref$BooleanRef3, 2);
            case 21:
                androidx.compose.runtime.h1 h1Var7 = (androidx.compose.runtime.h1) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (((in.swiggy.android.compose.search.result.overlays.e0) ((androidx.compose.runtime.h1) obj3).getValue()).f37026a == ((in.swiggy.android.compose.search.result.overlays.e0) obj4).f37026a) {
                    ((Function1) h1Var7.getValue()).invoke(new in.swiggy.android.compose.search.core.m(zBooleanValue));
                }
                return Unit.f87273a;
            case 22:
                androidx.compose.runtime.h1 h1Var8 = (androidx.compose.runtime.h1) obj4;
                Function1 function6 = (Function1) obj3;
                List list2 = (List) obj2;
                String str6 = (String) obj;
                str6.getClass();
                if (str6.length() - ((String) h1Var8.getValue()).length() > 2) {
                    function6.invoke(in.swiggy.android.composer.feature.shoppingList.ui.b.c(str6, list2));
                    h1Var8.setValue("");
                } else {
                    h1Var8.setValue(str6);
                }
                return Boolean.TRUE;
            case 23:
                y2 y2Var = (y2) obj4;
                Resources resources = (Resources) obj3;
                in.swiggy.android.composer.feature.shoppingList.data.c cVar9 = (in.swiggy.android.composer.feature.shoppingList.data.c) obj2;
                if (!((Boolean) obj).booleanValue() && ((Number) y2Var.getValue()).intValue() >= 25) {
                    String string3 = resources.getString(in.swiggy.android.composer.d.max_limit_text);
                    string3.getClass();
                    cVar9.f38904d.invoke(new in.swiggy.dls.componentkit.snackbar.datamodels.g(string3, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.a("😄", new in.swiggy.android.composer.feature.referral.ui.pop.a(4)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 1500L, false, (in.swiggy.android.dls.a) null, 84));
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 24:
                ((Function1) obj3).invoke(Integer.valueOf(((ICartService) obj4).getCart().c0((MenuItem) obj2)));
                return Unit.f87273a;
            case 25:
                Bitmap bitmap = (Bitmap) obj4;
                new Canvas(bitmap).drawBitmap((Bitmap) obj, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (Paint) null);
                ImageView imageView = (ImageView) ((View) obj2).findViewById(in.swiggy.android.dash.h.blurred_background_image_view);
                ((in.swiggy.android.dash.tracking.b) obj3).getClass();
                if (imageView != null) {
                    imageView.setVisibility(0);
                    com.bumptech.glide.c.d(imageView.getContext()).p(bitmap).a(new in.swiggy.android.commonsui.glide.b().F(new in.swiggy.android.commonsui.glide.transformations.blur.a(imageView.getContext(), 20, 1), true)).P(imageView);
                }
                return Unit.f87273a;
            case 26:
                Function0 function0 = (Function0) obj2;
                ((Boolean) obj).getClass();
                ((ConstraintLayout) obj4).removeView((ComposeView) obj3);
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.dish.customisation.viewmodels.j jVar = (in.swiggy.android.dish.customisation.viewmodels.j) obj4;
                final in.swiggy.android.dish.customisation.viewmodels.h hVar5 = (in.swiggy.android.dish.customisation.viewmodels.h) obj3;
                String str7 = (String) obj2;
                io.reactivex.d dVar3 = (io.reactivex.d) obj;
                dVar3.getClass();
                io.reactivex.internal.operators.flowable.a0 a0VarI = dVar3.i(io.reactivex.android.schedulers.b.a());
                final boolean z8 = z7 ? 1 : 0;
                io.reactivex.functions.b bVar3 = new io.reactivex.functions.b() { // from class: in.swiggy.android.dish.customisation.viewmodels.i
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj6) {
                        int i13 = z8;
                        h hVar6 = (h) hVar5;
                        switch (i13) {
                            case 0:
                                hVar6.invoke(obj6);
                                break;
                            default:
                                hVar6.invoke(obj6);
                                break;
                        }
                    }
                };
                final in.swiggy.android.dish.customisation.viewmodels.h hVar6 = new in.swiggy.android.dish.customisation.viewmodels.h(jVar, z3 ? 1 : 0);
                final int i13 = z3 ? 1 : 0;
                LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) a0VarI.l(bVar3, new io.reactivex.functions.b() { // from class: in.swiggy.android.dish.customisation.viewmodels.i
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj6) {
                        int i14 = i13;
                        h hVar7 = (h) hVar6;
                        switch (i14) {
                            case 0:
                                hVar7.invoke(obj6);
                                break;
                            default:
                                hVar7.invoke(obj6);
                                break;
                        }
                    }
                });
                jVar.r = lambdaSubscriber;
                in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, jVar.f43461h);
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar3 = jVar.f43458e;
                MenuItemInCart menuItemInCart = jVar.f43459f;
                in.swiggy.android.customisationsheets.sheets.viewmodels.i iVar3 = new in.swiggy.android.customisationsheets.sheets.viewmodels.i(0);
                Restaurant restaurant = jVar.f43465l;
                aVar3.getClass();
                menuItemInCart.getClass();
                str7.getClass();
                ((MutableLiveData) aVar3.b).setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.b(menuItemInCart, str7, iVar3, restaurant)));
                return Unit.f87273a;
            case 28:
                ((in.swiggy.android.dish.dishviewmodels.i0) obj4).i((MenuItem) obj2, (Restaurant) obj3);
                return Unit.f87273a;
            default:
                ((in.swiggy.android.dish.pdp.viewmodels.h) obj4).d4((MenuItem) obj2, (Restaurant) obj3);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ i(int i2, Object obj, Object obj2, Object obj3) {
        this.f3490a = i2;
        this.b = obj;
        this.f3491c = obj2;
        this.f3492d = obj3;
    }

    public /* synthetic */ i(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, Function1 function1, int i2) {
        this.f3490a = i2;
        this.b = lifecycleOwner;
        this.f3492d = lifecycleOwner2;
        this.f3491c = function1;
    }

    public /* synthetic */ i(Function1 function1, Object obj, Object obj2, int i2) {
        this.f3490a = i2;
        this.f3491c = function1;
        this.b = obj;
        this.f3492d = obj2;
    }

    public /* synthetic */ i(Ref$FloatRef ref$FloatRef, androidx.compose.foundation.gestures.h1 h1Var, Ref$FloatRef ref$FloatRef2, androidx.compose.foundation.gestures.j jVar) {
        this.f3490a = 2;
        this.b = ref$FloatRef;
        this.f3491c = h1Var;
        this.f3492d = ref$FloatRef2;
    }
}
