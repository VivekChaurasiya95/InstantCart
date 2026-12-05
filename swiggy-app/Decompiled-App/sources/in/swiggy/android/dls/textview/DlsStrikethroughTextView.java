package in.swiggy.android.dls.textview;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class DlsStrikethroughTextView extends DlsTextView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsStrikethroughTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        setPaintFlags(getPaintFlags() | 16);
    }

    public /* synthetic */ DlsStrikethroughTextView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DlsStrikethroughTextView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }
}
