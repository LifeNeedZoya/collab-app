# Trello Clone - API Endpoints

## Base URL

```
http://localhost:5000/
```

---

## Authentication

### Register

```
POST /auth/register
Body: { email, username, password, full_name }
Response: { user, token }
```

### Login

```
POST /auth/login
Body: { email, password }
Response: { user, token }
```

### Logout

```
POST /auth/logout
Headers: Authorization: Bearer {token}
Response: { success: true }
```

### Verify Email

```
POST /auth/verify-email
Body: { token }
Response: { success: true }
```

### Forgot Password

```
POST /auth/forgot-password
Body: { email }
Response: { success: true }
```

### Reset Password

```
POST /auth/reset-password
Body: { token, new_password }
Response: { success: true }
```

### Get Current User

```
GET /auth/me
Headers: Authorization: Bearer {token}
Response: { user }
```

---

## Users

### Get User Profile

```
GET /users/:userId
Response: { user }
```

### Update User Profile

```
PUT /users/:userId
Body: { full_name, bio, avatar_url }
Response: { user }
```

### Upload Avatar

```
POST /users/:userId/avatar
Body: FormData { file }
Response: { avatar_url }
```

### Get User Boards

```
GET /users/:userId/boards
Query: ?starred=true
Response: { boards: [] }
```

### Get User Notifications

```
GET /users/:userId/notifications
Query: ?is_read=false&limit=20&offset=0
Response: { notifications: [], total }
```

### Mark Notification as Read

```
PUT /users/:userId/notifications/:notificationId/read
Response: { notification }
```

### Mark All Notifications as Read

```
PUT /users/:userId/notifications/read-all
Response: { success: true }
```

---

## Workspaces

### List Workspaces

```
GET /workspaces
Query: ?user_id={userId}
Response: { workspaces: [] }
```

### Create Workspace

```
POST /workspaces
Body: { name, description, slug, visibility }
Response: { workspace }
```

### Get Workspace

```
GET /workspaces/:workspaceId
Response: { workspace }
```

### Update Workspace

```
PUT /workspaces/:workspaceId
Body: { name, description, visibility }
Response: { workspace }
```

### Delete Workspace

```
DELETE /workspaces/:workspaceId
Response: { success: true }
```

### Get Workspace Boards

```
GET /workspaces/:workspaceId/boards
Response: { boards: [] }
```

### Get Workspace Members

```
GET /workspaces/:workspaceId/members
Response: { members: [] }
```

### Add Workspace Member

```
POST /workspaces/:workspaceId/members
Body: { user_id, role }
Response: { member }
```

### Update Member Role

```
PUT /workspaces/:workspaceId/members/:memberId
Body: { role }
Response: { member }
```

### Remove Workspace Member

```
DELETE /workspaces/:workspaceId/members/:memberId
Response: { success: true }
```

---

## Boards

### List Boards

```
GET /boards
Query: ?workspace_id={workspaceId}&starred=true
Response: { boards: [] }
```

### Create Board

```
POST /boards
Body: { workspace_id, name, description, background_color, visibility }
Response: { board }
```

### Get Board

```
GET /boards/:boardId
Response: { board, lists: [], members: [] }
```

### Update Board

```
PUT /boards/:boardId
Body: { name, description, background_color, background_image_url, visibility }
Response: { board }
```

### Close Board

```
PUT /boards/:boardId/close
Response: { board }
```

### Reopen Board

```
PUT /boards/:boardId/reopen
Response: { board }
```

### Delete Board

```
DELETE /boards/:boardId
Response: { success: true }
```

### Star Board

```
POST /boards/:boardId/star
Response: { board }
```

### Unstar Board

```
DELETE /boards/:boardId/star
Response: { board }
```

### Get Board Members

```
GET /boards/:boardId/members
Response: { members: [] }
```

### Add Board Member

```
POST /boards/:boardId/members
Body: { user_id, role }
Response: { member }
```

### Update Board Member Role

```
PUT /boards/:boardId/members/:memberId
Body: { role }
Response: { member }
```

### Remove Board Member

```
DELETE /boards/:boardId/members/:memberId
Response: { success: true }
```

### Get Board Labels

```
GET /boards/:boardId/labels
Response: { labels: [] }
```

### Get Board Activity

```
GET /boards/:boardId/activity
Query: ?limit=50&offset=0
Response: { activities: [], total }
```

---

## Lists

### Get Lists

```
GET /boards/:boardId/lists
Query: ?archived=false
Response: { lists: [] }
```

### Create List

```
POST /boards/:boardId/lists
Body: { name, position }
Response: { list }
```

### Get List

```
GET /lists/:listId
Response: { list, cards: [] }
```

### Update List

```
PUT /lists/:listId
Body: { name, position }
Response: { list }
```

### Archive List

```
PUT /lists/:listId/archive
Response: { list }
```

### Unarchive List

```
PUT /lists/:listId/unarchive
Response: { list }
```

### Move List

```
PUT /lists/:listId/move
Body: { position, board_id }
Response: { list }
```

### Copy List

```
POST /lists/:listId/copy
Body: { name, position }
Response: { list }
```

---

## Cards

### Get Cards

```
GET /lists/:listId/cards
Query: ?archived=false
Response: { cards: [] }
```

### Create Card

```
POST /lists/:listId/cards
Body: { title, description, position, due_date }
Response: { card }
```

### Get Card

```
GET /cards/:cardId
Response: { card, members: [], labels: [], checklists: [], comments: [], attachments: [] }
```

### Update Card

```
PUT /cards/:cardId
Body: { title, description, due_date, start_date, is_completed, cover_color, cover_image_url }
Response: { card }
```

### Move Card

```
PUT /cards/:cardId/move
Body: { list_id, position }
Response: { card }
```

### Copy Card

```
POST /cards/:cardId/copy
Body: { list_id, title, position }
Response: { card }
```

### Archive Card

```
PUT /cards/:cardId/archive
Response: { card }
```

### Unarchive Card

```
PUT /cards/:cardId/unarchive
Response: { card }
```

### Delete Card

```
DELETE /cards/:cardId
Response: { success: true }
```

---

## Card Members

### Get Card Members

```
GET /cards/:cardId/members
Response: { members: [] }
```

### Add Card Member

```
POST /cards/:cardId/members
Body: { user_id }
Response: { member }
```

### Remove Card Member

```
DELETE /cards/:cardId/members/:userId
Response: { success: true }
```

---

## Labels

### Create Label

```
POST /boards/:boardId/labels
Body: { name, color }
Response: { label }
```

### Update Label

```
PUT /labels/:labelId
Body: { name, color }
Response: { label }
```

### Delete Label

```
DELETE /labels/:labelId
Response: { success: true }
```

### Add Label to Card

```
POST /cards/:cardId/labels
Body: { label_id }
Response: { success: true }
```

### Remove Label from Card

```
DELETE /cards/:cardId/labels/:labelId
Response: { success: true }
```

---

## Checklists

### Get Checklists

```
GET /cards/:cardId/checklists
Response: { checklists: [] }
```

### Create Checklist

```
POST /cards/:cardId/checklists
Body: { title, position }
Response: { checklist }
```

### Update Checklist

```
PUT /checklists/:checklistId
Body: { title, position }
Response: { checklist }
```

### Delete Checklist

```
DELETE /checklists/:checklistId
Response: { success: true }
```

---

## Checklist Items

### Get Checklist Items

```
GET /checklists/:checklistId/items
Response: { items: [] }
```

### Create Checklist Item

```
POST /checklists/:checklistId/items
Body: { content, position, due_date, assigned_to }
Response: { item }
```

### Update Checklist Item

```
PUT /checklist-items/:itemId
Body: { content, is_completed, position, due_date, assigned_to }
Response: { item }
```

### Toggle Checklist Item

```
PUT /checklist-items/:itemId/toggle
Response: { item }
```

### Delete Checklist Item

```
DELETE /checklist-items/:itemId
Response: { success: true }
```

---

## Comments

### Get Comments

```
GET /cards/:cardId/comments
Query: ?limit=50&offset=0
Response: { comments: [], total }
```

### Create Comment

```
POST /cards/:cardId/comments
Body: { content }
Response: { comment }
```

### Update Comment

```
PUT /comments/:commentId
Body: { content }
Response: { comment }
```

### Delete Comment

```
DELETE /comments/:commentId
Response: { success: true }
```

---

## Attachments

### Get Attachments

```
GET /cards/:cardId/attachments
Response: { attachments: [] }
```

### Upload Attachment

```
POST /cards/:cardId/attachments
Body: FormData { file }
Response: { attachment }
```

### Add Link Attachment

```
POST /cards/:cardId/attachments/link
Body: { url, name }
Response: { attachment }
```

### Set Cover Image

```
PUT /attachments/:attachmentId/cover
Response: { attachment }
```

### Delete Attachment

```
DELETE /attachments/:attachmentId
Response: { success: true }
```

---

## Custom Fields

### Get Custom Fields

```
GET /boards/:boardId/custom-fields
Response: { custom_fields: [] }
```

### Create Custom Field

```
POST /boards/:boardId/custom-fields
Body: { name, field_type, options, position }
Response: { custom_field }
```

### Update Custom Field

```
PUT /custom-fields/:fieldId
Body: { name, options, position }
Response: { custom_field }
```

### Delete Custom Field

```
DELETE /custom-fields/:fieldId
Response: { success: true }
```

### Set Card Custom Field Value

```
PUT /cards/:cardId/custom-fields/:fieldId
Body: { value }
Response: { custom_field_value }
```

### Get Card Custom Field Values

```
GET /cards/:cardId/custom-fields
Response: { custom_field_values: [] }
```

---

## Activities

### Get Board Activities

```
GET /boards/:boardId/activities
Query: ?limit=50&offset=0&action_type=create_card
Response: { activities: [], total }
```

### Get Card Activities

```
GET /cards/:cardId/activities
Query: ?limit=50&offset=0
Response: { activities: [], total }
```

### Get User Activities

```
GET /users/:userId/activities
Query: ?limit=50&offset=0
Response: { activities: [], total }
```

---

## Search

### Global Search

```
GET /search
Query: ?q={query}&boards={boardIds}&workspace_id={workspaceId}
Response: { boards: [], cards: [], users: [] }
```

### Search Cards

```
GET /search/cards
Query: ?q={query}&board_id={boardId}&label_ids={labelIds}&member_ids={memberIds}&due_date={range}
Response: { cards: [], total }
```

---

## WebSocket Events

### Connection

```
ws://api.trello-clone.com/ws?token={jwt_token}
```

### Subscribe to Board

```
{ "type": "subscribe", "channel": "board:{boardId}" }
```

### Events Received

```
{ "type": "card:created", "data": { card } }
{ "type": "card:updated", "data": { card } }
{ "type": "card:moved", "data": { card, old_list_id, new_list_id } }
{ "type": "card:deleted", "data": { card_id } }
{ "type": "list:created", "data": { list } }
{ "type": "list:updated", "data": { list } }
{ "type": "list:moved", "data": { list } }
{ "type": "comment:created", "data": { comment } }
{ "type": "member:added", "data": { member } }
{ "type": "member:removed", "data": { member_id } }
```

---

## Response Status Codes

- `200 OK` - Request succeeded
- `201 Created` - Resource created
- `204 No Content` - Request succeeded, no content to return
- `400 Bad Request` - Invalid request data
- `401 Unauthorized` - Authentication required
- `403 Forbidden` - Insufficient permissions
- `404 Not Found` - Resource not found
- `409 Conflict` - Resource conflict (e.g., duplicate)
- `422 Unprocessable Entity` - Validation errors
- `429 Too Many Requests` - Rate limit exceeded
- `500 Internal Server Error` - Server error

---

## Error Response Format

```json
{
  "error": {
    "code": "VALIDATION_ERROR",
    "message": "Invalid input data",
    "details": [
      {
        "field": "email",
        "message": "Email is required"
      }
    ]
  }
}
```

---

## Rate Limiting

- **Authentication endpoints**: 5 requests per minute
- **Read operations**:
