package com.newrelic.agent.android.aei;

import androidx.compose.ui.layout.d1;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeViewDetails;
import java.io.IOException;
import java.util.Map;
import java.util.function.Consumer;
import org.apache.commons.io.filefilter.AndFileFilter;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.OrFileFilter;
import org.apache.commons.io.monitor.FileAlterationMonitor;
import org.apache.commons.io.monitor.FileAlterationObserver;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24891a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f24891a = i2;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f24891a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Map) obj2).remove((Integer) obj);
                break;
            case 1:
                ((SessionReplayConfiguration) obj2).lambda$processCustomMaskingRules$0((SessionReplayConfiguration.CustomMaskingRule) obj);
                break;
            case 2:
                ((ComposeViewDetails) obj2).lambda$new$0((d1) obj);
                break;
            case 3:
                ((Exception) obj2).addSuppressed((IOException) obj);
                break;
            case 4:
                ((IOException) obj2).addSuppressed((IOException) obj);
                break;
            case 5:
                ((AndFileFilter) obj2).addFileFilter((IOFileFilter) obj);
                break;
            case 6:
                ((OrFileFilter) obj2).addFileFilter((IOFileFilter) obj);
                break;
            default:
                ((FileAlterationMonitor) obj2).addObserver((FileAlterationObserver) obj);
                break;
        }
    }
}
