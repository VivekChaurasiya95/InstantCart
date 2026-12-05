package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* JADX INFO: loaded from: classes3.dex */
public final class ExpandedMenuView extends ListView implements m, b0, AdapterView.OnItemClickListener {
    public static final int[] b = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f407a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(context, attributeSet, b, i2);
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(zVarJ.t(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(zVarJ.t(1));
        }
        zVarJ.K();
    }

    @Override // androidx.appcompat.view.menu.b0
    public final void a(n nVar) {
        this.f407a = nVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean b(p pVar) {
        return this.f407a.r(pVar, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        b((p) getAdapter().getItem(i2));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }
}
