package in.swiggy.android.mndutils.interfaces;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ActionButtonData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActionButtonData f57140a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f57141c;

    public i(ActionButtonData actionButtonData, String str, BusinessLine businessLine) {
        str.getClass();
        businessLine.getClass();
        this.f57140a = actionButtonData;
        this.b = str;
        this.f57141c = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f57140a, iVar.f57140a) && Intrinsics.e(this.b, iVar.b) && this.f57141c == iVar.f57141c;
    }

    public final int hashCode() {
        ActionButtonData actionButtonData = this.f57140a;
        return this.f57141c.hashCode() + defpackage.w.b((actionButtonData == null ? 0 : actionButtonData.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        return "LaunchDialer(actionButtonData=" + this.f57140a + ", screenName=" + this.b + ", businessLine=" + this.f57141c + ")";
    }
}
