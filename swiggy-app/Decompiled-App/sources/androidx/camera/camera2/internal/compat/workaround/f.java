package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.UseTorchAsFlashQuirk;
import androidx.camera.camera2.internal.d1;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.v0;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.descriptors.j;
import kotlinx.serialization.json.ClassDiscriminatorMode;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements coil3.util.e, kotlinx.serialization.modules.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1037a;

    public f(int i2) {
        switch (i2) {
            case 2:
                this.f1037a = androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
                break;
            case 3:
            default:
                this.f1037a = ((StillCaptureFlashStopRepeatingQuirk) androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(StillCaptureFlashStopRepeatingQuirk.class)) != null;
                break;
            case 4:
                this.f1037a = androidx.camera.core.internal.compat.quirk.a.f1656a.b(SurfaceOrderQuirk.class) != null;
                break;
        }
    }

    public static c0 h(c0 c0Var) {
        d1 d1Var = new d1();
        d1Var.f1047a = c0Var.f1431c;
        Iterator it = Collections.unmodifiableList(c0Var.f1430a).iterator();
        while (it.hasNext()) {
            ((HashSet) d1Var.f1049d).add((h0) it.next());
        }
        d1Var.c(c0Var.b);
        v0 v0VarJ = v0.j();
        v0VarJ.r(androidx.camera.camera2.impl.b.q0(CaptureRequest.FLASH_MODE), 0);
        d1Var.c(new androidx.camera.camera2.impl.b(a1.b(v0VarJ), 7));
        return d1Var.d();
    }

    @Override // coil3.util.e
    public boolean a(coil3.size.f fVar) {
        return this.f1037a;
    }

    @Override // kotlinx.serialization.modules.e
    public void b(kotlin.reflect.c cVar, kotlin.reflect.c cVar2, KSerializer kSerializer) {
        com.facebook.appevents.internal.e eVarD = kSerializer.getDescriptor().d();
        if ((eVarD instanceof kotlinx.serialization.descriptors.e) || Intrinsics.e(eVarD, h.b)) {
            androidx.compose.runtime.f.j("Serializer for ", ((kotlin.jvm.internal.f) cVar2).f(), " can't be registered as a subclass for polymorphic serialization because its kind ", eVarD, " is not concrete. To work with multiple hierarchies, register it as a base class.");
            return;
        }
        if (this.f1037a) {
            if (Intrinsics.e(eVarD, j.f88493c) || Intrinsics.e(eVarD, j.f88494d) || (eVarD instanceof kotlinx.serialization.descriptors.f) || (eVarD instanceof i)) {
                androidx.compose.runtime.f.j("Serializer for ", ((kotlin.jvm.internal.f) cVar2).f(), " of kind ", eVarD, " cannot be serialized polymorphically with class discriminator.");
            }
        }
    }

    @Override // coil3.util.e
    public boolean c() {
        return this.f1037a;
    }

    @Override // kotlinx.serialization.modules.e
    public void g(kotlin.reflect.c cVar, Function1 function1) {
        cVar.getClass();
        function1.getClass();
    }

    public boolean i() {
        return this.f1037a;
    }

    public boolean j(ArrayList arrayList, boolean z) {
        if (!this.f1037a || !z) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ((CaptureRequest) it.next()).get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean k() {
        if (this.f1037a) {
            return false;
        }
        this.f1037a = true;
        notifyAll();
        return true;
    }

    public void l(boolean z) {
        this.f1037a = z;
    }

    public boolean m(ArrayList arrayList, boolean z) {
        if (!this.f1037a || !z) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) ((CaptureRequest) it.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
            if (iIntValue == 2 || iIntValue == 3) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.modules.e
    public void d(kotlin.reflect.c cVar, Function1 function1) {
    }

    @Override // kotlinx.serialization.modules.e
    public void f(kotlin.reflect.c cVar, Function1 function1) {
    }

    public f(kotlinx.serialization.json.i iVar) {
        this.f1037a = iVar.f88629h != ClassDiscriminatorMode.NONE;
    }

    public f(f1 f1Var, int i2) {
        switch (i2) {
            case 3:
                this.f1037a = f1Var.a(UseTorchAsFlashQuirk.class);
                break;
            default:
                this.f1037a = f1Var.a(Preview3AThreadCrashQuirk.class);
                break;
        }
    }

    public /* synthetic */ f(boolean z, boolean z2) {
        this.f1037a = z;
    }
}
