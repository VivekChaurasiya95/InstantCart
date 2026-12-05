package in.swiggy.android.mxn.instamart.bindingadapter;

import android.content.Context;
import android.view.View;
import com.facebook.appevents.internal.e;
import in.swiggy.android.imCart.listeners.m;
import in.swiggy.android.widget.instamart.item.kit.pdp.c;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59749a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f59750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f59751d;

    public /* synthetic */ a(View view, m mVar, int i2, int i3) {
        this.f59749a = i3;
        this.b = view;
        this.f59750c = mVar;
        this.f59751d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f59749a;
        int i3 = 3;
        int i4 = 1;
        int i5 = this.f59751d;
        m mVar = this.f59750c;
        View view = this.b;
        switch (i2) {
            case 0:
                view.postDelayed(new a(view, mVar, i5, i4), 100L);
                break;
            case 1:
                try {
                    int[] iArr = {(int) view.getX(), iArr[1], view.getBottom(), view.getTop()};
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    iArr[0] = iArr2[0];
                    Context context = view.getContext();
                    context.getClass();
                    if (!(e.q(context) instanceof c)) {
                        mVar.l0(i5, iArr);
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 2:
                view.postDelayed(new a(view, mVar, i5, i3), 100L);
                break;
            default:
                try {
                    int[] iArr3 = {(int) view.getX(), iArr[1], view.getBottom(), view.getTop()};
                    int[] iArr4 = new int[2];
                    view.getLocationInWindow(iArr4);
                    iArr3[0] = iArr4[0];
                    Context context2 = view.getContext();
                    context2.getClass();
                    if (!(e.q(context2) instanceof c)) {
                        mVar.l0(i5, iArr3);
                    }
                } catch (Exception unused2) {
                    return;
                }
                break;
        }
    }
}
