package com.moengage.core.internal.logger;

import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.imPdp.views.IMPdpChildLayout;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24181a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f24184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f24185f;

    public /* synthetic */ j(View view, View view2, com.google.android.material.snackbar.e eVar, NestedScrollView nestedScrollView, int i2) {
        this.f24181a = 1;
        this.f24182c = view;
        this.f24183d = view2;
        this.f24184e = eVar;
        this.f24185f = nestedScrollView;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24181a) {
            case 0:
                k kVar = (k) this.f24182c;
                int i2 = this.b;
                String str = (String) this.f24183d;
                List list = (List) this.f24184e;
                Throwable th = (Throwable) this.f24185f;
                synchronized (kVar.f24189e) {
                    try {
                        if (!StringsKt.T(str)) {
                            List list2 = kVar.f24187c;
                            String str2 = (String) h.b.get(Integer.valueOf(i2));
                            if (str2 == null) {
                                str2 = "verbose";
                            }
                            String strG = in.swiggy.android.feature.logout.a.G(System.currentTimeMillis());
                            r rVar = e.f24174a;
                            String string = "";
                            if (th != null) {
                                Throwable cause = th;
                                while (true) {
                                    if (cause == null) {
                                        StringWriter stringWriter = new StringWriter();
                                        PrintWriter printWriter = new PrintWriter(stringWriter);
                                        th.printStackTrace(printWriter);
                                        printWriter.flush();
                                        string = stringWriter.toString();
                                        string.getClass();
                                    } else if (!(cause instanceof UnknownHostException)) {
                                        cause = cause.getCause();
                                    }
                                }
                            }
                            list2.add(new com.moengage.core.internal.model.logging.e(str2, strG, new com.moengage.core.internal.model.logging.f(str, list, string)));
                            int i3 = kVar.f24188d + 1;
                            kVar.f24188d = i3;
                            if (i3 == 30) {
                                kVar.a();
                            }
                        }
                        break;
                    } catch (Throwable unused) {
                    }
                    break;
                }
                break;
            case 1:
                View view = (View) this.f24182c;
                View view2 = (View) this.f24183d;
                com.google.android.material.snackbar.e eVar = (com.google.android.material.snackbar.e) this.f24184e;
                NestedScrollView nestedScrollView = (NestedScrollView) this.f24185f;
                int i4 = this.b;
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int[] iArr2 = new int[2];
                view2.getLocationInWindow(iArr2);
                eVar.k(nestedScrollView, 0, 0, iArr2[1], iArr[1] - i4);
                break;
            default:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f24182c;
                int i5 = this.b;
                RecyclerView recyclerView = (RecyclerView) this.f24183d;
                IMPdpChildLayout iMPdpChildLayout = (IMPdpChildLayout) this.f24184e;
                NestedScrollView nestedScrollView2 = (NestedScrollView) this.f24185f;
                linearLayoutManager.D0(i5);
                recyclerView.post(new in.swiggy.android.feature.collection.i(iMPdpChildLayout, nestedScrollView2, linearLayoutManager, i5, 1));
                break;
        }
    }

    public /* synthetic */ j(int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f24181a = i3;
        this.f24182c = obj;
        this.b = i2;
        this.f24183d = obj2;
        this.f24184e = obj3;
        this.f24185f = obj4;
    }
}
