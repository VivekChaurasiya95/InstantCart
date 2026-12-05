package com.bumptech.glide.load.engine;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Appendable f15316a;
    public boolean b = true;

    public y(Appendable appendable) {
        this.f15316a = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i2, int i3) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z = this.b;
        Appendable appendable = this.f15316a;
        boolean z2 = false;
        if (z) {
            this.b = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i3 - 1) == '\n') {
            z2 = true;
        }
        this.b = z2;
        appendable.append(charSequence, i2, i3);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c2) throws IOException {
        boolean z = this.b;
        Appendable appendable = this.f15316a;
        if (z) {
            this.b = false;
            appendable.append("  ");
        }
        this.b = c2 == '\n';
        appendable.append(c2);
        return this;
    }
}
