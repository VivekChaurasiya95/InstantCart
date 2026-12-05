package com.bumptech.glide.request.transition;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.widget.ImageView;
import com.bumptech.glide.request.target.f;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15598a;
    public final boolean b;

    public a(int i2, boolean z) {
        this.f15598a = i2;
        this.b = z;
    }

    @Override // com.bumptech.glide.request.transition.d
    public final boolean a(Object obj, f fVar) {
        Drawable drawable = (Drawable) obj;
        ImageView imageView = fVar.f15589a;
        Drawable drawable2 = imageView.getDrawable();
        if (drawable2 == null) {
            drawable2 = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawable2, drawable});
        transitionDrawable.setCrossFadeEnabled(this.b);
        transitionDrawable.startTransition(this.f15598a);
        imageView.setImageDrawable(transitionDrawable);
        return true;
    }
}
