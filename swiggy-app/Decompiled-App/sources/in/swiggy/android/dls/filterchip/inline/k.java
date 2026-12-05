package in.swiggy.android.dls.filterchip.inline;

import android.view.MotionEvent;
import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45124a;
    public final /* synthetic */ View b;

    public /* synthetic */ k(View view, int i2) {
        this.f45124a = i2;
        this.b = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2 = this.f45124a;
        View view2 = this.b;
        switch (i2) {
            case 0:
                CompactInlineChip compactInlineChip = (CompactInlineChip) view2;
                int i3 = CompactInlineChip.f45082l;
                if (motionEvent.getAction() == 0 && compactInlineChip.hasOnClickListeners() && compactInlineChip.isClickable()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(compactInlineChip, Haptic.Weak);
                }
                break;
            default:
                InlineChip inlineChip = (InlineChip) view2;
                int i4 = InlineChip.I;
                if (motionEvent.getAction() == 0 && inlineChip.hasOnClickListeners() && inlineChip.isClickable()) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(inlineChip, inlineChip.D);
                }
                break;
        }
        return false;
    }
}
