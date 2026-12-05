package com.newrelic.agent.android.sessionReplay.capture;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.u;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeTreeCapture;
import com.newrelic.agent.android.sessionReplay.internal.ViewPrivacyUtils;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.util.ComposeChecker;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayCapture {
    private ComposeTreeCapture composeTreeCapture;
    private SessionReplayThingyRecorder recorder;

    public SessionReplayCapture(AgentConfiguration agentConfiguration) {
        SessionReplayThingyRecorder sessionReplayThingyRecorder = new SessionReplayThingyRecorder(agentConfiguration);
        this.recorder = sessionReplayThingyRecorder;
        this.composeTreeCapture = new ComposeTreeCapture(sessionReplayThingyRecorder);
    }

    private SessionReplayViewThingyInterface recursivelyCapture(View view, boolean z, boolean z2) {
        if (ViewPrivacyUtils.isBlocked(view)) {
            return this.recorder.recordBlockedView(view);
        }
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            if (!ComposeChecker.isComposeUsed(view.getContext()) || !(view instanceof u)) {
                int i2 = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (i2 >= viewGroup.getChildCount()) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt != null && shouldRecordView(childAt)) {
                        String effectivePrivacyTag = ViewPrivacyUtils.getEffectivePrivacyTag(childAt);
                        boolean zEquals = ComposeSessionReplayConstants.PrivacyTags.MASK.equals(effectivePrivacyTag);
                        boolean zEquals2 = ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(effectivePrivacyTag);
                        if (z && !zEquals2) {
                            childAt.setTag(R.id.newrelic_privacy, ComposeSessionReplayConstants.PrivacyTags.MASK);
                        }
                        if (z2 && !zEquals) {
                            childAt.setTag(R.id.newrelic_privacy, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
                        }
                        arrayList.add(recursivelyCapture(viewGroup.getChildAt(i2), zEquals, zEquals2));
                    }
                    i2++;
                }
            } else {
                return this.composeTreeCapture.captureComposeView((u) view);
            }
        }
        SessionReplayViewThingyInterface sessionReplayViewThingyInterfaceRecordView = this.recorder.recordView(view);
        sessionReplayViewThingyInterfaceRecordView.setSubviews(arrayList);
        return sessionReplayViewThingyInterfaceRecordView;
    }

    private boolean shouldRecordView(View view) {
        return view.getGlobalVisibleRect(new Rect(), new Point()) && view.getVisibility() == 0 && view.getAlpha() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public SessionReplayViewThingyInterface capture(View view, AgentConfiguration agentConfiguration) {
        return recursivelyCapture(view, false, false);
    }
}
