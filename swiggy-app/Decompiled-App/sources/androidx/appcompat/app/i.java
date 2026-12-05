package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f265a;
    public final int b;

    public i(@NonNull Context context, int i2) {
        this.f265a = new e(new ContextThemeWrapper(context, j.h(context, i2)));
        this.b = i2;
    }

    public final void a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        e eVar = this.f265a;
        eVar.f239i = charSequence;
        eVar.f240j = onClickListener;
    }

    public final void b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        e eVar = this.f265a;
        eVar.f237g = charSequence;
        eVar.f238h = onClickListener;
    }

    public final j c() {
        j jVarCreate = create();
        jVarCreate.show();
        return jVarCreate;
    }

    @NonNull
    public j create() {
        e eVar = this.f265a;
        j jVar = new j(eVar.f232a, this.b);
        View view = eVar.f235e;
        h hVar = jVar.f267g;
        if (view != null) {
            hVar.w = view;
        } else {
            CharSequence charSequence = eVar.f234d;
            if (charSequence != null) {
                hVar.f252d = charSequence;
                TextView textView = hVar.u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = eVar.f233c;
            if (drawable != null) {
                hVar.s = drawable;
                ImageView imageView = hVar.t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    hVar.t.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = eVar.f236f;
        if (charSequence2 != null) {
            hVar.f253e = charSequence2;
            TextView textView2 = hVar.v;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = eVar.f237g;
        if (charSequence3 != null) {
            hVar.c(-1, charSequence3, eVar.f238h);
        }
        CharSequence charSequence4 = eVar.f239i;
        if (charSequence4 != null) {
            hVar.c(-2, charSequence4, eVar.f240j);
        }
        if (eVar.f243m != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) eVar.b.inflate(hVar.A, (ViewGroup) null);
            int i2 = eVar.p ? hVar.B : hVar.C;
            ListAdapter gVar = eVar.f243m;
            if (gVar == null) {
                gVar = new g(eVar.f232a, i2, R.id.text1, null);
            }
            hVar.x = gVar;
            hVar.y = eVar.q;
            if (eVar.n != null) {
                alertController$RecycleListView.setOnItemClickListener(new d(eVar, hVar));
            }
            if (eVar.p) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            hVar.f254f = alertController$RecycleListView;
        }
        View view2 = eVar.o;
        if (view2 != null) {
            hVar.f255g = view2;
            hVar.f256h = false;
        }
        jVar.setCancelable(eVar.f241k);
        if (eVar.f241k) {
            jVar.setCanceledOnTouchOutside(true);
        }
        jVar.setOnCancelListener(null);
        jVar.setOnDismissListener(null);
        androidx.appcompat.view.menu.o oVar = eVar.f242l;
        if (oVar != null) {
            jVar.setOnKeyListener(oVar);
        }
        return jVar;
    }

    @NonNull
    public Context getContext() {
        return this.f265a.f232a;
    }

    public i setNegativeButton(int i2, DialogInterface.OnClickListener onClickListener) {
        e eVar = this.f265a;
        eVar.f239i = eVar.f232a.getText(i2);
        eVar.f240j = onClickListener;
        return this;
    }

    public i setPositiveButton(int i2, DialogInterface.OnClickListener onClickListener) {
        e eVar = this.f265a;
        eVar.f237g = eVar.f232a.getText(i2);
        eVar.f238h = onClickListener;
        return this;
    }

    public i setTitle(CharSequence charSequence) {
        this.f265a.f234d = charSequence;
        return this;
    }

    public i setView(View view) {
        this.f265a.o = view;
        return this;
    }

    public i(Context context) {
        this(context, j.h(context, 0));
    }
}
