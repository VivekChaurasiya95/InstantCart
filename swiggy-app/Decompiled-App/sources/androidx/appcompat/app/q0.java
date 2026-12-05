package androidx.appcompat.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f294a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f296d;

    public q0(View view, String str) {
        this.f294a = view;
        this.b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f295c != null) {
            break;
        }
        View view2 = this.f294a;
        Context context = view2.getContext();
        while (true) {
            String str2 = this.b;
            if (context == null) {
                int id = view2.getId();
                if (id == -1) {
                    str = "";
                } else {
                    str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                }
                com.google.gson.internal.c.p(defpackage.w.v("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view "), view2.getClass(), str);
                return;
            }
            try {
                if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                    this.f295c = method;
                    this.f296d = context;
                    break;
                }
            } catch (NoSuchMethodException unused) {
            }
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
        }
        try {
            this.f295c.invoke(this.f296d, view);
        } catch (IllegalAccessException e2) {
            kotlinx.io.a.l("Could not execute non-public method for android:onClick", e2);
        } catch (InvocationTargetException e3) {
            kotlinx.io.a.l("Could not execute method for android:onClick", e3);
        }
    }
}
