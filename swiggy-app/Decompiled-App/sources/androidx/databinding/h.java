package androidx.databinding;

import android.R;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DataBinderMapperImpl f10124a;

    static {
        DataBinderMapperImpl dataBinderMapperImpl = new DataBinderMapperImpl();
        dataBinderMapperImpl.f10102a = new HashSet();
        dataBinderMapperImpl.b = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        dataBinderMapperImpl.f10103c = copyOnWriteArrayList;
        dataBinderMapperImpl.e(new in.swiggy.android.DataBinderMapperImpl());
        copyOnWriteArrayList.add("in.swiggy.kyc_helper_dfm.DataBinderMapperImpl");
        f10124a = dataBinderMapperImpl;
    }

    public static z a(View view) {
        z zVarL = z.l(view);
        if (zVarL != null) {
            return zVarL;
        }
        Object tag = view.getTag();
        if (!(tag instanceof String)) {
            com.google.gson.internal.c.t("View is not a binding layout");
            return null;
        }
        DataBinderMapperImpl dataBinderMapperImpl = f10124a;
        int iD = dataBinderMapperImpl.d((String) tag);
        if (iD != 0) {
            return dataBinderMapperImpl.b(null, view, iD);
        }
        com.google.gson.internal.c.t(defpackage.w.j(tag, "View is not a binding layout. Tag: "));
        return null;
    }

    public static z b(g gVar, ViewGroup viewGroup, int i2, int i3) {
        int childCount = viewGroup.getChildCount();
        int i4 = childCount - i2;
        DataBinderMapperImpl dataBinderMapperImpl = f10124a;
        if (i4 == 1) {
            return dataBinderMapperImpl.b(gVar, viewGroup.getChildAt(childCount - 1), i3);
        }
        View[] viewArr = new View[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            viewArr[i5] = viewGroup.getChildAt(i5 + i2);
        }
        return dataBinderMapperImpl.c(gVar, viewArr, i3);
    }

    public static z c(View view) {
        while (view != null) {
            z zVarL = z.l(view);
            if (zVarL != null) {
                return zVarL;
            }
            Object tag = view.getTag();
            if (tag instanceof String) {
                String str = (String) tag;
                if (str.startsWith("layout") && str.endsWith("_0")) {
                    char cCharAt = str.charAt(6);
                    int iIndexOf = str.indexOf(47, 7);
                    if (cCharAt == '/') {
                        if (iIndexOf == -1) {
                            return null;
                        }
                    } else if (cCharAt == '-' && iIndexOf != -1 && str.indexOf(47, iIndexOf + 1) == -1) {
                        return null;
                    }
                }
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public static z d(LayoutInflater layoutInflater, int i2, ViewGroup viewGroup, boolean z, g gVar) {
        boolean z2 = viewGroup != null && z;
        return z2 ? b(gVar, viewGroup, z2 ? viewGroup.getChildCount() : 0, i2) : f10124a.b(gVar, layoutInflater.inflate(i2, viewGroup, z), i2);
    }

    public static z e(Activity activity, int i2) {
        activity.setContentView(i2);
        return b(null, (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content), 0, i2);
    }
}
