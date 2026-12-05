package in.swiggy.dls.componentkit.scenes;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextSwitcher;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class DLSTextSwitcher extends TextSwitcher {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f81943d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThemeType f81944a;
    public DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81945c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DLSTextSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    public final void a(ThemeType themeType) {
        DlsTextView dlsTextView;
        this.f81944a = themeType;
        if (themeType == null || (dlsTextView = this.b) == null) {
            return;
        }
        dlsTextView.C(themeType);
    }

    public final void setTextInternal(int i2) {
        try {
            String strValueOf = String.valueOf(i2);
            if (Intrinsics.e(this.f81945c, strValueOf)) {
                return;
            }
            setText(strValueOf);
            this.f81945c = strValueOf;
        } catch (Exception unused) {
            String strValueOf2 = String.valueOf(i2);
            setText(strValueOf2);
            this.f81945c = strValueOf2;
        }
    }
}
