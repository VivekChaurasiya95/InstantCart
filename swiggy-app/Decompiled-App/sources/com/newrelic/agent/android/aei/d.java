package com.newrelic.agent.android.aei;

import in.swiggy.android.commonsui.view.illustration.Action;
import java.io.Writer;
import java.util.Objects;
import java.util.function.Predicate;
import org.apache.commons.io.comparator.CompositeFileComparator;
import org.apache.commons.io.file.DeleteOption;
import org.apache.commons.io.file.PathUtils;
import org.apache.commons.io.file.StandardDeleteOption;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24893a;

    public /* synthetic */ d(int i2) {
        this.f24893a = i2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f24893a) {
            case 0:
                return AEITrace.lambda$parseThreadsData$0((String) obj);
            case 1:
                return AEITrace.lambda$parseThreadsData$1((String) obj);
            case 2:
                String str = ((in.swiggy.android.commonsui.view.illustration.c) obj).b;
                return str != null && str.equals(Action.REFRESH_PAGE.getKey());
            case 3:
                return CompositeFileComparator.lambda$compare$2((Integer) obj);
            case 4:
                return PathUtils.lambda$overrideReadOnly$2((DeleteOption) obj);
            case 5:
                return StandardDeleteOption.lambda$overrideReadOnly$0((DeleteOption) obj);
            default:
                return Objects.nonNull((Writer) obj);
        }
    }
}
