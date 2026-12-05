package com.afollestad.materialdialogs.internal.main;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.afollestad.materialdialogs.b;
import com.afollestad.materialdialogs.e;
import com.afollestad.materialdialogs.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f13938a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f13939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13940d;

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f13938a = paint;
        int i2 = g.md_divider_height;
        Context context2 = getContext();
        context2.getClass();
        this.b = context2.getResources().getDimensionPixelSize(i2);
        setWillNotDraw(false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(context.getResources().getDimension(g.md_divider_height));
        paint.setAntiAlias(true);
    }

    private final int getDividerColor() {
        b bVar = this.f13939c;
        if (bVar == null) {
            Intrinsics.l("dialog");
            throw null;
        }
        Context context = bVar.getContext();
        context.getClass();
        return com.afollestad.materialdialogs.utils.b.c(context, null, Integer.valueOf(e.md_divider_color), null, 10);
    }

    public final Paint a() {
        int dividerColor = getDividerColor();
        Paint paint = this.f13938a;
        paint.setColor(dividerColor);
        return paint;
    }

    @NotNull
    public final b getDialog() {
        b bVar = this.f13939c;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("dialog");
        throw null;
    }

    public final int getDividerHeight() {
        return this.b;
    }

    public final boolean getDrawDivider() {
        return this.f13940d;
    }

    public final void setDialog(@NotNull b bVar) {
        bVar.getClass();
        this.f13939c = bVar;
    }

    public final void setDrawDivider(boolean z) {
        this.f13940d = z;
        invalidate();
    }
}
