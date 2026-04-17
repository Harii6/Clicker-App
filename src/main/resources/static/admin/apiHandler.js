class ApiHandler {
    constructor(baseUrl, tableContainerId, fields) {
        this.baseUrl = baseUrl;
        this.tableContainer = document.getElementById(tableContainerId);
        this.fields = fields; // array of {id, inputId} for form inputs
    }

    getInputData() {
        const data = {}

        this.fields.forEach(f => {
            const el = document.getElementById(f.inputId);
            if (el.type === "number") {
                if (el.value === "") {
                    throw new Error(`${f.id} is empty`);
                }
                const num = Number(el.value);
                if (isNaN(num)) {
                    throw new Error(`${f.id} is not a valid number`);
                }
                data[f.id] = num;
            } else {
                 const value = el.value.trim();

                 if (value === "") {
                     throw new Error(`${f.id} cannot be empty`);
                 }

                 data[f.id] = value;
             }
        });
            return data
    }

     async loadAll() {
     const response = await fetch(this.baseUrl)
     if (!response.ok) throw new Error("HTTP error " + response.status);
             const data = await response.json();
             

             this.renderTable(data);
     }

     async loadOne(idInputId) {
     const id = document.getElementById(idInputId).value;
     const response = await fetch(`${this.baseUrl}/${id}`)
     if (!response.ok) throw new Error("HTTP error " + response.status);
     const data = await response.json();
     this.renderTable([data]);

     }
     /*
      async create() {
      const data = this.getInputData()
      console.log("SENDING TO BACKEND:", data);
      const response = await fetch(this.baseUrl, {
                  method: "POST",
                  headers: {"Content-Type": "application/json"},
                  body: JSON.stringify(data)
              });

              if (!response.ok) throw new Error("HTTP error " + response.status);
              await this.loadAll();

      }*/

      async create() {
          const data = this.getInputData();

          // Check exactly what is being sent
          console.log("Attempting to send data:", data);

          try {
              const response = await fetch(this.baseUrl, {
                  method: "POST",
                  headers: { "Content-Type": "application/json" },
                  body: JSON.stringify(data)
              });

              if (!response.ok) {
                  // Get the actual error message from the Spring Boot server
                  const errorText = await response.text();
                  console.error("Server rejected the request!");
                  console.error("Status:", response.status);
                  console.error("Server Message:", errorText);
                  return; // Stop here so we don't call loadAll()
              }

              console.log("Success! Data saved.");
              await this.loadAll();
          } catch (err) {
              console.error("Fetch failed entirely:", err);
          }
      }

      async update(idInputId) {
              const id = document.getElementById(idInputId).value;
              const data = this.getInputData();

              const response = await fetch(`${this.baseUrl}/${id}`, {
                  method: "PUT",
                  headers: {"Content-Type": "application/json"},
                  body: JSON.stringify(data)
              });
              if (!response.ok) throw new Error("HTTP error " + response.status);
              await this.loadAll();
          }

      async delete(idInputId) {
              const id = document.getElementById(idInputId).value;
              const response = await fetch(`${this.baseUrl}/${id}`, { method: "DELETE" });
              if (!response.ok) throw new Error("HTTP error " + response.status);
              await this.loadAll();
          }

      renderTable(items) {
              if (!items || items.length === 0) {
                  this.tableContainer.innerHTML = "<p>No data found.</p>";
                  return;
              }

              let html = `<table class="table table-striped table-hover">
                              <thead><tr>`;

              // Skip array fields in headers
              Object.keys(items[0]).forEach(key => {
                  if (Array.isArray(items[0][key])) return;
                  html += `<th>${key}</th>`;
              });

              html += `</tr></thead><tbody>`;

              items.forEach(item => {
                  html += `<tr>`;
                  Object.keys(item).forEach(key => {
                      const value = item[key];
                      if (Array.isArray(value)) return; // skip employees array
                      if (typeof value === "object" && value !== null) {
                          html += `<td>${value.name ?? value.id}</td>`;
                      } else {
                          html += `<td>${value}</td>`;
                      }
                  });
                  html += `</tr>`;
              });

              html += `</tbody></table>`;
              this.tableContainer.innerHTML = html;
              console.log(html)

          }




    }

