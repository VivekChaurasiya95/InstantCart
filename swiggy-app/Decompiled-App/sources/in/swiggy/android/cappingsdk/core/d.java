package in.swiggy.android.cappingsdk.core;

import in.swiggy.android.cappingsdk.ILogger$Level;
import in.swiggy.android.commons.utils.w;
import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30860a;
    public final ILogger$Level b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DateFormat f30861c;

    public d(ILogger$Level iLogger$Level) {
        iLogger$Level.getClass();
        this.b = ILogger$Level.NONE;
        DateFormat dateTimeInstance = DateFormat.getDateTimeInstance();
        this.f30861c = dateTimeInstance;
        this.b = iLogger$Level;
        this.f30860a = c.f30859a[iLogger$Level.ordinal()] == 1 ? dateTimeInstance.format(new Date()).toString() : null;
    }

    public final void a(String str) {
        c();
        String str2 = this.f30860a;
        if (str2 != null) {
            w.e("CappingSDK", str2 + " -> " + str);
        }
    }

    public final void b(String str) {
        c();
        String str2 = this.f30860a;
        if (str2 != null) {
            w.h("CappingSDK", str2 + " -> " + str);
        }
    }

    public final void c() {
        String string;
        if (c.f30859a[this.b.ordinal()] == 1) {
            string = this.f30861c.format(new Date()).toString();
        } else {
            string = null;
        }
        this.f30860a = string;
    }

    public final void d(String str) {
        c();
        String str2 = this.f30860a;
        if (str2 != null) {
            w.o("CappingSDK", str2 + " -> " + str);
        }
    }
}
