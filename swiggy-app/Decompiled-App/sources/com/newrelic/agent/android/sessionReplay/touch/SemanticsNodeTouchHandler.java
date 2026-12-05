package com.newrelic.agent.android.sessionReplay.touch;

import android.view.View;
import androidx.compose.ui.geometry.c;
import androidx.compose.ui.platform.u;
import androidx.compose.ui.semantics.t;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposePrivacyUtils;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SemanticsNodeTouchHandler {
    private static final int MASKED_TOUCH_ID = -1;
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private final SessionReplayConfiguration sessionReplayConfiguration;

    public SemanticsNodeTouchHandler(SessionReplayConfiguration sessionReplayConfiguration) {
        this.sessionReplayConfiguration = sessionReplayConfiguration;
    }

    private boolean isNodeContainsPoint(c cVar, int i2, int i3) {
        float f2 = i2;
        if (f2 < cVar.f6993a || f2 > cVar.f6994c) {
            return false;
        }
        float f3 = i3;
        return f3 >= cVar.b && f3 <= cVar.f6995d;
    }

    private boolean shouldMaskTouch(t tVar) {
        if (this.sessionReplayConfiguration.isMaskAllUserTouches()) {
            return true;
        }
        ComposePrivacyUtils composePrivacyUtils = ComposePrivacyUtils.INSTANCE;
        if (composePrivacyUtils.hasBlockedAncestor(tVar)) {
            return true;
        }
        return ComposeSessionReplayConstants.Modes.CUSTOM.equals(this.sessionReplayConfiguration.getMode()) && ComposeSessionReplayConstants.PrivacyTags.MASK.equals(composePrivacyUtils.getEffectivePrivacyTag(tVar));
    }

    public Object findNodeAtPosition(t tVar, int i2, int i3) {
        if (tVar == null || !isNodeContainsPoint(tVar.g(), i2, i3)) {
            return null;
        }
        List listJ = t.j(7, tVar);
        if (!listJ.isEmpty()) {
            Iterator it = listJ.iterator();
            while (it.hasNext()) {
                Object objFindNodeAtPosition = findNodeAtPosition((t) it.next(), i2, i3);
                if (objFindNodeAtPosition != null) {
                    return objFindNodeAtPosition;
                }
            }
        }
        return tVar;
    }

    public Object getComposeSemanticsNode(View view, int i2, int i3) {
        if (view != null && view.getParent() != null) {
            try {
                if (view instanceof u) {
                    return findNodeAtPosition(((u) view).getSemanticsOwner().a(), i2, i3);
                }
                if (view.getParent() instanceof u) {
                    return findNodeAtPosition(((u) view.getParent()).getSemanticsOwner().a(), i2, i3);
                }
                return null;
            } catch (Exception e2) {
                log.warn("Failed to access Compose SemanticsNode: " + e2.getMessage());
            }
        }
        return null;
    }

    public int getSemanticsNodeStableId(t tVar) {
        if (tVar == null) {
            return -1;
        }
        boolean zShouldMaskTouch = shouldMaskTouch(tVar);
        int i2 = tVar.f8250f;
        if (!zShouldMaskTouch) {
            return i2;
        }
        log.debug("Touch masked for node: " + i2);
        return -1;
    }
}
