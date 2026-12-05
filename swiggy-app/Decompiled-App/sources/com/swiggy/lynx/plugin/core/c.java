package com.swiggy.lynx.plugin.core;

import android.content.Intent;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements f {

    @NotNull
    public static final a Companion = new a();
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f26952c = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.swiggy.lynx.plugin.core.CoreRequestPlugin$sharedPreferences$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.b.b.getApplicationContext().getSharedPreferences("core.plugin.data.storage", 0);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.swiggy.lynx.plugin.core.showheader.c f26953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26954e;

    public c(AppCompatActivity appCompatActivity) {
        this.b = appCompatActivity;
    }

    public final void D(com.swiggy.lynx.plugin.core.dialogalert.c cVar, final String str, final SwiggyLynxWebView swiggyLynxWebView) {
        cVar.getClass();
        str.getClass();
        final com.afollestad.materialdialogs.b bVar = new com.afollestad.materialdialogs.b(this.b);
        bVar.a();
        com.afollestad.materialdialogs.b.e(bVar, cVar.b);
        com.afollestad.materialdialogs.b.b(bVar, cVar.f26967a);
        com.afollestad.materialdialogs.b.d(bVar, cVar.f26968c, new Function1<com.afollestad.materialdialogs.b, Unit>() { // from class: com.swiggy.lynx.plugin.core.CoreRequestPlugin$processDialogAlert$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                com.afollestad.materialdialogs.b bVar2 = (com.afollestad.materialdialogs.b) obj;
                bVar2.getClass();
                bVar.a();
                bVar2.dismiss();
                com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, aVar, aVar.serializer(), 6);
                return Unit.f87273a;
            }
        });
        bVar.show();
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    public boolean d(final com.swiggy.lynx.webinterface.c cVar) {
        Object next;
        Object next2;
        cVar.getClass();
        final String str = this.f26954e;
        if (str == null) {
            return false;
        }
        com.swiggy.lynx.plugin.core.showheader.c cVar2 = this.f26953d;
        if (cVar2 == null) {
            com.swiggy.lynx.webinterface.b.a(cVar, str, null, 246);
            return true;
        }
        List list = cVar2.f26983c;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((com.swiggy.lynx.plugin.core.common.c) next).f26957c, "primary"));
        com.swiggy.lynx.plugin.core.common.c cVar3 = (com.swiggy.lynx.plugin.core.common.c) next;
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.e(((com.swiggy.lynx.plugin.core.common.c) next2).f26957c, "secondary"));
        com.swiggy.lynx.plugin.core.common.c cVar4 = (com.swiggy.lynx.plugin.core.common.c) next2;
        com.afollestad.materialdialogs.b bVar = new com.afollestad.materialdialogs.b(this.b);
        bVar.a();
        com.afollestad.materialdialogs.b.e(bVar, cVar2.f26982a);
        com.afollestad.materialdialogs.b.b(bVar, cVar2.b);
        com.afollestad.materialdialogs.b.d(bVar, cVar3 != null ? cVar3.b : null, new Function1<com.afollestad.materialdialogs.b, Unit>() { // from class: com.swiggy.lynx.plugin.core.CoreRequestPlugin$handleBackPress$1$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((com.afollestad.materialdialogs.b) obj).getClass();
                com.swiggy.lynx.webinterface.b.a(cVar, str, null, 246);
                com.swiggy.lynx.webinterface.b.b(cVar, false, null, null, null, 30);
                return Unit.f87273a;
            }
        });
        com.afollestad.materialdialogs.b.c(bVar, cVar4 != null ? cVar4.b : null, CoreRequestPlugin$handleBackPress$1$1$1$2.b);
        bVar.show();
        return true;
    }

    @Override // com.swiggy.lynx.plugin.core.f
    public void v(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        fVar.getClass();
        str.getClass();
        this.b.finish();
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }
}
