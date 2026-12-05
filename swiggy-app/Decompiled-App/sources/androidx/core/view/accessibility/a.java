package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9867a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9868c;

    public a(int i2, e eVar, int i3) {
        this.f9867a = i2;
        this.b = eVar;
        this.f9868c = i3;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f9867a);
        this.b.f9883a.performAction(this.f9868c, bundle);
    }
}
