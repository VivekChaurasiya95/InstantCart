package in.swiggy.android.rive;

import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.ViewModelInstance;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends coil3.svg.internal.a {
    public final File b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewModelInstance f62956c;

    public s(File file, ViewModelInstance viewModelInstance) {
        this.b = file;
        this.f62956c = viewModelInstance;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.b.equals(sVar.b) && Intrinsics.e(this.f62956c, sVar.f62956c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        ViewModelInstance viewModelInstance = this.f62956c;
        return iHashCode + (viewModelInstance == null ? 0 : viewModelInstance.hashCode());
    }

    public final String toString() {
        return "SwiggyRiveFile(file=" + this.b + ", defaultVmi=" + this.f62956c + ")";
    }
}
