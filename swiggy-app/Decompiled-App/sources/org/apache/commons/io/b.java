package org.apache.commons.io;

import java.util.Set;
import java.util.function.IntPredicate;
import org.apache.commons.io.input.CharacterSetFilterReader;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements IntPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88917a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f88917a = i2;
        this.b = obj;
    }

    @Override // java.util.function.IntPredicate
    public final boolean test(int i2) {
        int i3 = this.f88917a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                return ((FileSystem) obj).isIllegalFileNameChar(i2);
            default:
                return CharacterSetFilterReader.lambda$toIntPredicate$0((Set) obj, i2);
        }
    }
}
