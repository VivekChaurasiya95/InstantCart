package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 extends y0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f862e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(AppCompatTextView appCompatTextView) {
        super(appCompatTextView);
        this.f862e = appCompatTextView;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.h, androidx.appcompat.widget.x0
    public final void v(int i2, float f2) {
        super/*android.widget.TextView*/.setLineHeight(i2, f2);
    }
}
