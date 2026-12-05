package in.swiggy.android.commons.utils;

import android.app.Application;
import android.os.Build;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static final UUID b = new UUID(1186680826959645954L, -5988876978535335093L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f31959a;

    public d(Application application) {
        this.f31959a = application;
    }

    public final com.airbnb.lottie.parser.l a() {
        Application application = this.f31959a;
        int i2 = application.getResources().getDisplayMetrics().widthPixels;
        int i3 = application.getResources().getDisplayMetrics().heightPixels;
        com.airbnb.lottie.parser.l lVar = new com.airbnb.lottie.parser.l(5);
        lVar.b = i2;
        return lVar;
    }

    public final y b(a aVar, String str, String str2) {
        y yVar = new y();
        yVar.g(str);
        ((in.swiggy.android.dependencyconfig.d) aVar).f41467a.getClass();
        yVar.a();
        yVar.k();
        String str3 = Build.VERSION.RELEASE;
        yVar.m();
        yVar.l(Build.VERSION.SDK_INT);
        yVar.c(str2);
        String str4 = Build.MODEL;
        yVar.j();
        String str5 = Build.MANUFACTURER;
        yVar.i();
        String str6 = Build.PRODUCT;
        yVar.n();
        Application application = this.f31959a;
        yVar.b(application.getResources().getDisplayMetrics().densityDpi);
        yVar.o(application.getResources().getDisplayMetrics().widthPixels);
        yVar.h(application.getResources().getDisplayMetrics().heightPixels);
        yVar.e(Calendar.getInstance().getTimeZone().getDisplayName());
        yVar.f(new SimpleDateFormat("Z").format(Calendar.getInstance(DesugarTimeZone.getTimeZone("GMT"), Locale.getDefault()).getTime()));
        yVar.d(System.currentTimeMillis());
        return yVar;
    }
}
