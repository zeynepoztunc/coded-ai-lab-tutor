// SonarQubeIssue.js
export class SonarQubeIssue {
    constructor(issueData) {
      this.rule = issueData.rule;
      this.message = issueData.message;
      this.line = issueData.line;
      this.startLine = issueData.textRange.startLine;
      this.endLine = issueData.textRange.endLine;
      this.startOffset = issueData.textRange.startOffset;
      this.endOffset = issueData.textRange.endOffset;
    }
  
    // Method to display the issue (can be expanded or modified)
    display() {
      return `Rule: ${this.rule}, Message: ${this.message}, Line: ${this.line}, Range: ${this.startLine}-${this.endLine}, Offset: ${this.startOffset}-${this.endOffset}`;
    }
  }
  