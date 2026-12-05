package in.swiggy.android.commonapp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t1 extends androidx.databinding.z {
    public in.swiggy.android.mvvm.viewmodels.dynamicWidget.a A;
    public final FrameLayout w;
    public final androidx.compose.runtime.internal.b x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    public t1(androidx.databinding.g gVar, View view, FrameLayout frameLayout, androidx.compose.runtime.internal.b bVar, androidx.compose.runtime.internal.b bVar2, androidx.compose.runtime.internal.b bVar3) {
        super(0, view, gVar);
        this.w = frameLayout;
        this.x = bVar;
        this.y = bVar2;
        this.z = bVar3;
    }

    public static t1 Z(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        return (t1) androidx.databinding.z.s(layoutInflater, in.swiggy.android.commonapp.i.fragment_dynamic_widget, viewGroup, false, null);
    }

    public abstract void a0(in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVar);
}
