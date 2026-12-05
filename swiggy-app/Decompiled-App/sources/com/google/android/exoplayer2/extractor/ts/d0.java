package com.google.android.exoplayer2.extractor.ts;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.a1;
import com.google.firebase.sessions.settings.RemoteSettings;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17578a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f17580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f17581e;

    public d0(int i2, int i3, int i4) {
        String string;
        if (i2 != Integer.MIN_VALUE) {
            StringBuilder sb = new StringBuilder(12);
            sb.append(i2);
            sb.append(RemoteSettings.FORWARD_SLASH_STRING);
            string = sb.toString();
        } else {
            string = "";
        }
        this.f17580d = string;
        this.f17578a = i3;
        this.b = i4;
        this.f17579c = Integer.MIN_VALUE;
        this.f17581e = "";
    }

    public void a() {
        int i2 = this.f17579c;
        int i3 = i2 == Integer.MIN_VALUE ? this.f17578a : i2 + this.b;
        this.f17579c = i3;
        String str = (String) this.f17580d;
        this.f17581e = a1.i(com.appsflyer.internal.k.b(11, str), i3, str);
    }

    public void b() {
        if (this.f17579c != Integer.MIN_VALUE) {
            return;
        }
        defpackage.e.f("generateNewId() must be called before retrieving ids.");
    }

    public void c(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.f17578a, this.b);
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.c cVar = (in.swiggy.dls.common_component_kit.view.dotIndicator.model.c) this.f17581e;
        marginLayoutParams.setMargins(cVar.f79863a, cVar.b, cVar.f79864c, cVar.f79865d);
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.c cVar2 = (in.swiggy.dls.common_component_kit.view.dotIndicator.model.c) this.f17580d;
        view.setPadding(cVar2.f79863a, cVar2.b, cVar2.f79864c, cVar2.f79865d);
        view.setLayoutParams(marginLayoutParams);
    }

    public d0(int i2, int i3) {
        this(Integer.MIN_VALUE, i2, i3);
    }

    public d0(int i2, int i3, in.swiggy.dls.common_component_kit.view.dotIndicator.model.c cVar) {
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.c cVar2 = new in.swiggy.dls.common_component_kit.view.dotIndicator.model.c(0, 0, 15);
        this.f17578a = i2;
        this.b = i3;
        this.f17580d = cVar2;
        this.f17581e = cVar;
        this.f17579c = i2 + cVar.f79863a + cVar.f79864c;
    }
}
