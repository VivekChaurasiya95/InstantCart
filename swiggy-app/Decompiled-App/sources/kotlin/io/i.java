package kotlin.io;

import java.io.File;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f87409a;
    public final FileWalkDirection b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f87410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f87411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f87412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f87413f;

    public i(File file, FileWalkDirection fileWalkDirection, Function1 function1, Function1 function2, Function2 function3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        fileWalkDirection = (i3 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection;
        i2 = (i3 & 32) != 0 ? Integer.MAX_VALUE : i2;
        this.f87409a = file;
        this.b = fileWalkDirection;
        this.f87410c = function1;
        this.f87411d = function2;
        this.f87412e = function3;
        this.f87413f = i2;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new g(this);
    }
}
