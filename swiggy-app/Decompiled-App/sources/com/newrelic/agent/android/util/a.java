package com.newrelic.agent.android.util;

import java.util.function.IntFunction;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.comparator.CompositeFileComparator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24929a;

    public /* synthetic */ a(int i2) {
        this.f24929a = i2;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i2) {
        switch (this.f24929a) {
            case 0:
                return Streams.lambda$readAllLines$0(i2);
            case 1:
                return FileUtils.lambda$toSuffixes$18(i2);
            default:
                return CompositeFileComparator.lambda$new$0(i2);
        }
    }
}
