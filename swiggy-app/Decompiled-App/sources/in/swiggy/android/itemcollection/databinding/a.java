package in.swiggy.android.itemcollection.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.itemcollection.quicks.viewmodel.d;
import in.swiggy.dls.componentkit.menuitem.CustomAddItemButton;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends z {
    public final DlsStrikethroughTextView A;
    public d B;
    public final CustomAddItemButton w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final DlsTextView z;

    public a(g gVar, View view, CustomAddItemButton customAddItemButton, AppCompatImageView appCompatImageView, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsStrikethroughTextView dlsStrikethroughTextView) {
        super(4, view, gVar);
        this.w = customAddItemButton;
        this.x = appCompatImageView;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = dlsStrikethroughTextView;
    }
}
