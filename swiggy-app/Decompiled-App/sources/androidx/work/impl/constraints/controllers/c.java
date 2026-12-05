package androidx.work.impl.constraints.controllers;

import android.os.Build;
import androidx.work.NetworkType;
import androidx.work.impl.model.s;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12537c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.work.impl.constraints.trackers.e eVar, int i2) {
        super(eVar);
        this.b = i2;
        switch (i2) {
            case 2:
                eVar.getClass();
                super(eVar);
                this.f12537c = 7;
                break;
            case 3:
                eVar.getClass();
                super(eVar);
                this.f12537c = 7;
                break;
            case 4:
                eVar.getClass();
                super(eVar);
                this.f12537c = 9;
                break;
            default:
                eVar.getClass();
                this.f12537c = 6;
                break;
        }
    }

    @Override // androidx.work.impl.constraints.controllers.d
    public final boolean c(s sVar) {
        int i2 = this.b;
        sVar.getClass();
        switch (i2) {
            case 0:
                return sVar.f12662j.f12379c;
            case 1:
                return sVar.f12662j.f12381e;
            case 2:
                return sVar.f12662j.f12378a == NetworkType.CONNECTED;
            case 3:
                NetworkType networkType = sVar.f12662j.f12378a;
                if (networkType != NetworkType.UNMETERED) {
                    return Build.VERSION.SDK_INT >= 30 && networkType == NetworkType.TEMPORARILY_UNMETERED;
                }
                return true;
            default:
                return sVar.f12662j.f12382f;
        }
    }

    @Override // androidx.work.impl.constraints.controllers.b
    public final int d() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.f12537c;
    }

    @Override // androidx.work.impl.constraints.controllers.b
    public final boolean e(Object obj) {
        boolean zBooleanValue;
        switch (this.b) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                androidx.work.impl.constraints.f fVar = (androidx.work.impl.constraints.f) obj;
                fVar.getClass();
                int i2 = Build.VERSION.SDK_INT;
                boolean z = fVar.f12542a;
                if (i2 >= 26) {
                    if (z && fVar.b) {
                        return false;
                    }
                } else if (z) {
                    return false;
                }
                return true;
            case 3:
                androidx.work.impl.constraints.f fVar2 = (androidx.work.impl.constraints.f) obj;
                fVar2.getClass();
                return !fVar2.f12542a || fVar2.f12543c;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.work.impl.constraints.trackers.a aVar) {
        super(aVar);
        this.b = 1;
        aVar.getClass();
        this.f12537c = 5;
    }
}
