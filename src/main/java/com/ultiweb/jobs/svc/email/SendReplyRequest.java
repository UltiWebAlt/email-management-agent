package com.ultiweb.jobs.svc.email;

/**
 * Parameters for sending an existing or freshly created Gmail draft.
 */
public record SendReplyRequest(String sourceAccount, String draftId, String recipient, String subject, String body,
		String labelName, boolean redirectDraft, String sendIdentifier) {
}
