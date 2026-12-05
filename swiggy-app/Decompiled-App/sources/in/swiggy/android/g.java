package in.swiggy.android;

import android.view.View;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f51602a = new WeakHashMap();
    public static PopupWindow b;

    public static final void a(View view) {
        view.getClass();
        view.setOnTouchListener(new a(0));
    }
}
