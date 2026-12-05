package androidx.compose.ui.text.android;

import java.text.CharacterIterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements CharacterIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f8311a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8312c = 0;

    public c(CharSequence charSequence, int i2) {
        this.f8311a = charSequence;
        this.b = i2;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i2 = this.f8312c;
        if (i2 == this.b) {
            return (char) 65535;
        }
        return this.f8311a.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f8312c = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.b;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f8312c;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i2 = this.b;
        if (i2 == 0) {
            this.f8312c = i2;
            return (char) 65535;
        }
        int i3 = i2 - 1;
        this.f8312c = i3;
        return this.f8311a.charAt(i3);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i2 = this.f8312c + 1;
        this.f8312c = i2;
        int i3 = this.b;
        if (i2 < i3) {
            return this.f8311a.charAt(i2);
        }
        this.f8312c = i3;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i2 = this.f8312c;
        if (i2 <= 0) {
            return (char) 65535;
        }
        int i3 = i2 - 1;
        this.f8312c = i3;
        return this.f8311a.charAt(i3);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i2) {
        if (i2 > this.b || i2 < 0) {
            com.google.gson.internal.c.t("invalid position");
            return (char) 0;
        }
        this.f8312c = i2;
        return current();
    }
}
