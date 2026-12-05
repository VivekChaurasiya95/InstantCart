package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes3.dex */
public class y0 extends com.google.android.gms.auth.api.signin.internal.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f857d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(AppCompatTextView appCompatTextView) {
        super(appCompatTextView, 3);
        this.f857d = appCompatTextView;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.h, androidx.appcompat.widget.x0
    public final void r(int i2) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i2);
    }

    @Override // com.google.android.gms.auth.api.signin.internal.h, androidx.appcompat.widget.x0
    public final void z(int i2) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i2);
    }
}
