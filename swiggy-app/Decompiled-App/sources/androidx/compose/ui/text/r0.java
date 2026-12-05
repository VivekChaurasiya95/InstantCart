package androidx.compose.ui.text;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.CreationExtrasKt;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import com.google.mlkit.genai.common.GenAiException;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.q1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8627a;

    public /* synthetic */ r0(androidx.compose.ui.unit.f fVar) {
        this.f8627a = 4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f8627a) {
            case 0:
                obj.getClass();
                return new p(((Integer) obj).intValue());
            case 1:
                obj.getClass();
                return new androidx.compose.ui.text.style.e(((Integer) obj).intValue());
            case 2:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                androidx.compose.ui.text.style.q qVar = (Intrinsics.e(obj2, Boolean.FALSE) || obj2 == null) ? null : (androidx.compose.ui.text.style.q) ((Function1) s.f8632f.f12623c).invoke(obj2);
                qVar.getClass();
                int i2 = qVar.f8669a;
                Object obj3 = list.get(1);
                Boolean bool = obj3 != null ? (Boolean) obj3 : null;
                bool.getClass();
                return new androidx.compose.ui.text.style.r(i2, bool.booleanValue());
            case 3:
                obj.getClass();
                return new androidx.compose.ui.text.style.q(((Integer) obj).intValue());
            case 4:
                throw androidx.camera.camera2.internal.l.f(obj);
            case 5:
                return CreationExtrasKt.CreationExtras$lambda$0((MutableCreationExtras) obj);
            case 6:
                Context context = (Context) obj;
                context.getClass();
                ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
                if (contextWrapper != null) {
                    return contextWrapper.getBaseContext();
                }
                return null;
            case 7:
                Context context2 = (Context) obj;
                context2.getClass();
                if (context2 instanceof Activity) {
                    return (Activity) context2;
                }
                return null;
            case 8:
                androidx.navigation.a0 a0Var = (androidx.navigation.a0) obj;
                a0Var.getClass();
                return a0Var.f10944c;
            case 9:
                androidx.navigation.a0 a0Var2 = (androidx.navigation.a0) obj;
                a0Var2.getClass();
                if (!(a0Var2 instanceof androidx.navigation.c0)) {
                    return null;
                }
                androidx.navigation.c0 c0Var = (androidx.navigation.c0) a0Var2;
                return c0Var.j(c0Var.f10950g.b);
            case 10:
                View view = (View) obj;
                view.getClass();
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 11:
                View view2 = (View) obj;
                view2.getClass();
                Object tag = view2.getTag(androidx.navigation.u0.nav_controller_view_tag);
                if (tag instanceof WeakReference) {
                    return (androidx.navigation.q) ((WeakReference) tag).get();
                }
                if (tag instanceof androidx.navigation.q) {
                    return (androidx.navigation.q) tag;
                }
                return null;
            case 12:
                androidx.navigation.i0 i0Var = (androidx.navigation.i0) obj;
                i0Var.getClass();
                i0Var.b = true;
                return Unit.f87273a;
            case 13:
                Pair pair = (Pair) obj;
                pair.getClass();
                return (String) pair.f87263a;
            case 14:
                CreationExtras creationExtras = (CreationExtras) obj;
                creationExtras.getClass();
                return new androidx.navigation.internal.b(SavedStateHandleSupport.createSavedStateHandle(creationExtras));
            case 15:
                androidx.navigation.a0 a0Var3 = (androidx.navigation.a0) obj;
                a0Var3.getClass();
                return Integer.valueOf(a0Var3.b.f11041e);
            case 16:
                androidx.navigation.i0 i0Var2 = (androidx.navigation.i0) obj;
                i0Var2.getClass();
                i0Var2.f10996c = true;
                return Unit.f87273a;
            case 17:
                androidx.navigation.a0 a0Var4 = (androidx.navigation.a0) obj;
                a0Var4.getClass();
                androidx.navigation.c0 c0Var2 = a0Var4.f10944c;
                if (c0Var2 == null || c0Var2.f10950g.b != a0Var4.b.f11041e) {
                    return null;
                }
                return c0Var2;
            case 18:
                androidx.navigation.a0 a0Var5 = (androidx.navigation.a0) obj;
                a0Var5.getClass();
                androidx.navigation.c0 c0Var3 = a0Var5.f10944c;
                if (c0Var3 == null || c0Var3.f10950g.b != a0Var5.b.f11041e) {
                    return null;
                }
                return c0Var3;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                kotlinx.serialization.descriptors.a aVar = (kotlinx.serialization.descriptors.a) obj;
                q1 q1Var = z1.b;
                EmptyList emptyList = EmptyList.f87280a;
                aVar.a("type", q1Var, emptyList);
                aVar.a("value", com.facebook.internal.x.u("Any", new SerialDescriptor[0]), emptyList);
                return Unit.f87273a;
            case 21:
                return new androidx.navigation3.ui.a((androidx.navigation3.scene.b) obj);
            case 22:
                List list2 = (List) obj;
                list2.getClass();
                return new androidx.savedstate.serialization.serializers.g((KSerializer) CollectionsKt.U(list2), 0);
            case 23:
                List list3 = (List) obj;
                list3.getClass();
                return new androidx.savedstate.serialization.serializers.g((KSerializer) CollectionsKt.U(list3), 1);
            case 24:
                androidx.window.layout.c cVar = (androidx.window.layout.c) obj;
                cVar.getClass();
                return cVar;
            case 25:
                return (coil3.compose.h) obj;
            case 26:
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Float.valueOf(1.0f);
            case 28:
                return Float.valueOf(((Context) obj).getResources().getDisplayMetrics().density);
            default:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.a0 a0Var6 = com.mixpanel.android.sessionreplay.extensions.a.b;
                kotlin.reflect.k kVar = com.mixpanel.android.sessionreplay.extensions.a.f23626a[0];
                Boolean bool2 = Boolean.TRUE;
                a0Var6.getClass();
                b0Var.a(a0Var6, bool2);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ r0(int i2) {
        this.f8627a = i2;
    }
}
