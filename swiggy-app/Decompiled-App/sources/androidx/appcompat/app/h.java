package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public final int A;
    public final int B;
    public final int C;
    public final boolean D;
    public final f E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f250a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AlertController$RecycleListView f254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f255g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Button f257i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f258j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Message f259k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Button f260l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f261m;
    public Message n;
    public Button o;
    public CharSequence p;
    public Message q;
    public NestedScrollView r;
    public Drawable s;
    public ImageView t;
    public TextView u;
    public TextView v;
    public View w;
    public ListAdapter x;
    public final int z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f256h = false;
    public int y = -1;
    public final c F = new c(this, 0);

    public h(Context context, j jVar, Window window) {
        this.f250a = context;
        this.b = jVar;
        this.f251c = window;
        f fVar = new f();
        fVar.b = new WeakReference(jVar);
        this.E = fVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, androidx.appcompat.j.AlertDialog, androidx.appcompat.a.alertDialogStyle, 0);
        this.z = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.AlertDialog_android_layout, 0);
        typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.AlertDialog_buttonPanelSideLayout, 0);
        this.A = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.AlertDialog_listLayout, 0);
        typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.AlertDialog_multiChoiceItemLayout, 0);
        this.B = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.AlertDialog_singleChoiceItemLayout, 0);
        this.C = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.j.AlertDialog_listItemLayout, 0);
        this.D = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.AlertDialog_showTitle, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.j.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        jVar.f(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static ViewGroup b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void c(int i2, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.E.obtainMessage(i2, onClickListener) : null;
        if (i2 == -3) {
            this.p = charSequence;
            this.q = messageObtainMessage;
        } else if (i2 == -2) {
            this.f261m = charSequence;
            this.n = messageObtainMessage;
        } else if (i2 != -1) {
            com.google.gson.internal.c.t("Button does not exist");
        } else {
            this.f258j = charSequence;
            this.f259k = messageObtainMessage;
        }
    }
}
