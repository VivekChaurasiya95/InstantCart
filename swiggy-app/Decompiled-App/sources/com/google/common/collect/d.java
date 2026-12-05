package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import org.apache.commons.io.ByteOrderMark;
import org.apache.commons.io.FileSystemUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.filefilter.IOFileFilter;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23028a;

    public /* synthetic */ d(int i2) {
        this.f23028a = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f23028a) {
            case 0:
                return ((Collection) obj).spliterator();
            case 1:
                return ((Map.Entry) obj).getKey();
            case 2:
                return ((Map.Entry) obj).getValue();
            case 3:
                return ((String) obj).toString();
            case 4:
                return io.github.jamsesso.jsonlogic.evaluator.b.c(obj);
            case 5:
                return ((obj instanceof Double) && obj.toString().endsWith(".0")) ? Integer.valueOf(((Double) obj).intValue()) : obj;
            case 6:
                return obj.toString();
            case 7:
                return io.github.jamsesso.jsonlogic.utils.a.a(obj) ? new io.github.jamsesso.jsonlogic.utils.a(obj) : Collections.singleton(obj);
            case 8:
                return ((Collection) obj).stream();
            case 9:
                return FileSystemUtils.lambda$performCommand$0((String) obj);
            case 10:
                return FileUtils.lambda$toSuffixes$17((String) obj);
            case 11:
                IOFileFilter iOFileFilter = (IOFileFilter) obj;
                Objects.requireNonNull(iOFileFilter);
                return iOFileFilter;
            default:
                return Integer.valueOf(((ByteOrderMark) obj).length());
        }
    }
}
