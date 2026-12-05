package in.swiggy.android.widget.label.compose.factory;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f74585a;

    public c(BusinessLine businessLine) {
        businessLine.getClass();
        this.f74585a = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f74585a == ((c) obj).f74585a;
    }

    public final int hashCode() {
        return this.f74585a.hashCode() * 961;
    }

    public final String toString() {
        return "LabelRuntimeConfig(businessLine=" + this.f74585a + ", attributionExtras=null, attributionContext=null)";
    }
}
