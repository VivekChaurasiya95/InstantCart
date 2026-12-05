package in.swiggy.android.dagger.exoplayer;

import com.google.android.play.core.appupdate.b;
import in.swiggy.android.analytics.gtm.c;
import in.swiggy.android.commonsui.view.video.GenericEventData;
import in.swiggy.android.commonsui.view.video.IExoPlayerEventHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements IExoPlayerEventHandler, in.swiggy.android.analytics.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f39569a;

    public a(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f39569a = aVar;
    }

    public static c w(GenericEventData genericEventData, in.swiggy.android.analytics.interfaces.a aVar) {
        c cVarQ = aVar.q(genericEventData.getScreenName(), genericEventData.getObjectName(), genericEventData.getObjectValue(), genericEventData.getObjectPosition(), genericEventData.getSource());
        cVarQ.getClass();
        return cVarQ;
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void a(c cVar) {
        this.f39569a.a(cVar);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void b(c cVar) {
        this.f39569a.b(cVar);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c c(String str, String str2, int i2, String str3) {
        return this.f39569a.c(str, str2, i2, str3);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void d(c cVar) {
        this.f39569a.d(cVar);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void e(c cVar) {
        this.f39569a.e(cVar);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c f(int i2, String str, String str2, String str3, String str4) {
        return this.f39569a.f(i2, str, str2, str3, str4);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c g(String str, String str2, String str3, String str4) {
        return this.f39569a.g(str, str2, str3, str4);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void h(String str) {
        this.f39569a.h(str);
    }

    @Override // in.swiggy.android.commonsui.view.video.IExoPlayerEventHandler
    public final void handleImpressionEvent(GenericEventData genericEventData) {
        String objectName;
        if (genericEventData == null || (objectName = genericEventData.getObjectName()) == null || !b.v0(objectName)) {
            return;
        }
        a(w(genericEventData, this));
    }

    @Override // in.swiggy.android.commonsui.view.video.IExoPlayerEventHandler
    public final void handleOnClickEvent(GenericEventData genericEventData) {
        String objectName;
        if (genericEventData == null || (objectName = genericEventData.getObjectName()) == null || !b.v0(objectName)) {
            return;
        }
        d(w(genericEventData, this));
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c i(String str, String str2, String str3, String str4, String str5, Map map) {
        return this.f39569a.i(str, str2, str3, str4, str5, map);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void j(String str, ArrayList arrayList) {
        this.f39569a.j(str, arrayList);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void k(Object obj) {
        this.f39569a.k(obj);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c l(String str, String str2, String str3, String str4, Map map) {
        return this.f39569a.l(str, str2, str3, str4, map);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void m(c cVar) {
        this.f39569a.m(cVar);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c n(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return this.f39569a.n(str, str2, str3, str4, str5, str6, str7);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c o(String str, String str2, String str3, int i2, String str4, Map map) {
        return this.f39569a.o(str, str2, str3, i2, str4, map);
    }

    @Override // in.swiggy.android.commonsui.view.video.IExoPlayerEventHandler
    public final void onScreenViewed(String str) {
        if (b.v0(str != null ? StringsKt.u0(str).toString() : null)) {
            h(str);
        }
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void p(c cVar) {
        this.f39569a.p(cVar);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c q(String str, String str2, String str3, String str4, String str5) {
        return this.f39569a.q(str, str2, str3, str4, str5);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void r(c cVar) {
        this.f39569a.r(cVar);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c s(String str, String str2, String str3, int i2, String str4, Map map) {
        return this.f39569a.s(str, str2, str3, i2, str4, map);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c t(String str, String str2, String str3, int i2) {
        return this.f39569a.t(str, str2, str3, i2);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final void u(String str, String str2, List list) {
        this.f39569a.u(str, str2, list);
    }

    @Override // in.swiggy.android.analytics.interfaces.a
    public final c v(int i2, String str, String str2, String str3, Map map) {
        return this.f39569a.v(i2, str, str2, str3, map);
    }

    @Override // in.swiggy.android.commonsui.view.video.IExoPlayerEventHandler
    public final void onScreenViewed(GenericEventData genericEventData) {
        String objectName;
        if (genericEventData == null || (objectName = genericEventData.getObjectName()) == null || !b.v0(objectName)) {
            return;
        }
        p(w(genericEventData, this));
    }
}
